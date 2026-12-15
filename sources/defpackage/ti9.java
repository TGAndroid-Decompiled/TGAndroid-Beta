package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class ti9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public ti9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(ti9[] ti9VarArr) {
        if (ti9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[ti9VarArr.length];
        for (int i = 0; i < ti9VarArr.length; i++) {
            ti9 ti9Var = ti9VarArr[i];
            ti9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(ti9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(ti9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = ti9Var.c.iterator();
                while (it.hasNext()) {
                    q10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                td.t(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
