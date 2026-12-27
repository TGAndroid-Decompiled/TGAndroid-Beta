package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class dr9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public dr9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(dr9[] dr9VarArr) {
        if (dr9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[dr9VarArr.length];
        for (int i = 0; i < dr9VarArr.length; i++) {
            dr9 dr9Var = dr9VarArr[i];
            dr9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(dr9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(dr9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = dr9Var.c.iterator();
                while (it.hasNext()) {
                    z20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                te.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
