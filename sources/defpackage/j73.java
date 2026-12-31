package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class j73 extends ajb implements hu4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public j73(Object obj, hx2 hx2Var, byte b) {
        super(1, hx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final hx2 create(hx2 hx2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new j73((bma) obj, hx2Var, (byte) 0);
            default:
                return new j73((w83) obj, hx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        hx2 hx2Var = (hx2) obj;
        switch (b) {
            case 0:
                return ((j73) create(hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((j73) create(hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                fgf fgfVar = fgf.a;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                        return fgfVar;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                bma bmaVar = (bma) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) bmaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = bmaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) bmaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = bmaVar.c;
                        String str2 = bmaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            zla.a(context, str2);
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
                    if (fgfVar == dy2Var) {
                        return dy2Var;
                    }
                    return fgfVar;
                }
                qf6.o("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                this.b = true;
                Object invoke = ((w83) obj2).invoke(this);
                if (invoke == dy2Var) {
                    return dy2Var;
                }
                return invoke;
        }
    }
}
