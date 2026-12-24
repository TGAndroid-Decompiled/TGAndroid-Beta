package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class n93 extends lsb implements aw4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public n93(Object obj, nz2 nz2Var, byte b) {
        super(1, nz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final nz2 create(nz2 nz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new n93((sua) obj, nz2Var, (byte) 0);
            default:
                return new n93((ab3) obj, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        nz2 nz2Var = (nz2) obj;
        switch (b) {
            case 0:
                return ((n93) create(nz2Var)).invokeSuspend(emcVar);
            default:
                return ((n93) create(nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                emc emcVar = emc.a;
                if (z) {
                    if (z) {
                        icf.b(obj);
                        return emcVar;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                sua suaVar = (sua) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) suaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = suaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) suaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = suaVar.c;
                        String str2 = suaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            qua.a(context, str2);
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
                    if (emcVar == j03Var) {
                        return j03Var;
                    }
                    return emcVar;
                }
                vi6.l("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        icf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                this.b = true;
                Object invoke = ((ab3) obj2).invoke(this);
                if (invoke == j03Var) {
                    return j03Var;
                }
                return invoke;
        }
    }
}
