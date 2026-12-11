package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class e93 extends hob implements dv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public e93(Object obj, dz2 dz2Var, byte b) {
        super(1, dz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final dz2 create(dz2 dz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new e93((mra) obj, dz2Var, (byte) 0);
            default:
                return new e93((ra3) obj, dz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        dz2 dz2Var = (dz2) obj;
        switch (b) {
            case 0:
                return ((e93) create(dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((e93) create(dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                mhc mhcVar = mhc.a;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                        return mhcVar;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                mra mraVar = (mra) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) mraVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = mraVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) mraVar.e.getValue()).getAll().isEmpty()) {
                        Context context = mraVar.c;
                        String str2 = mraVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            kra.a(context, str2);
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
                    if (mhcVar == zz2Var) {
                        return zz2Var;
                    }
                    return mhcVar;
                }
                fu3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                this.b = true;
                Object invoke = ((ra3) obj2).invoke(this);
                if (invoke == zz2Var) {
                    return zz2Var;
                }
                return invoke;
        }
    }
}
