package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class d83 extends alb implements tt4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public d83(Object obj, dy2 dy2Var, byte b) {
        super(1, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new d83((noa) obj, dy2Var, (byte) 0);
            default:
                return new d83((q93) obj, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
            case 0:
                return ((d83) create(dy2Var)).invokeSuspend(jecVar);
            default:
                return ((d83) create(dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                jec jecVar = jec.a;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                        return jecVar;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                noa noaVar = (noa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) noaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = noaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) noaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = noaVar.c;
                        String str2 = noaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            loa.a(context, str2);
                        } else {
                            File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str2.concat(".xml"));
                            File file2 = new File(file.getPath() + ".bak");
                            file.delete();
                            file2.delete();
                        }
                    }
                    if (linkedHashSet != null) {
                        linkedHashSet.clear();
                    }
                    if (jecVar == zy2Var) {
                        return zy2Var;
                    }
                    return jecVar;
                }
                et3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                this.b = true;
                Object invoke = ((q93) obj2).invoke(this);
                if (invoke == zy2Var) {
                    return zy2Var;
                }
                return invoke;
        }
    }
}
