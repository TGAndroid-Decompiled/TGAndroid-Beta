package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class pi9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public pi9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(pi9[] pi9VarArr) {
        if (pi9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[pi9VarArr.length];
        for (int i = 0; i < pi9VarArr.length; i++) {
            pi9 pi9Var = pi9VarArr[i];
            pi9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(pi9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(pi9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = pi9Var.c.iterator();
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
