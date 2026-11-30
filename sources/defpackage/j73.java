package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class j73 extends vjb implements ws4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public j73(Object obj, kx2 kx2Var, byte b) {
        super(1, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final kx2 create(kx2 kx2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new j73((hna) obj, kx2Var, (byte) 0);
            default:
                return new j73((w83) obj, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        kx2 kx2Var = (kx2) obj;
        switch (b) {
            case 0:
                return ((j73) create(kx2Var)).invokeSuspend(edcVar);
            default:
                return ((j73) create(kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                edc edcVar = edc.a;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                        return edcVar;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                hna hnaVar = (hna) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) hnaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = hnaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) hnaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = hnaVar.c;
                        String str2 = hnaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            fna.a(context, str2);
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
                    if (edcVar == gy2Var) {
                        return gy2Var;
                    }
                    return edcVar;
                }
                js3.e("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                this.b = true;
                Object invoke = ((w83) obj2).invoke(this);
                if (invoke == gy2Var) {
                    return gy2Var;
                }
                return invoke;
        }
    }
}
