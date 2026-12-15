package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class si9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public si9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(si9[] si9VarArr) {
        if (si9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[si9VarArr.length];
        for (int i = 0; i < si9VarArr.length; i++) {
            si9 si9Var = si9VarArr[i];
            si9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(si9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(si9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = si9Var.c.iterator();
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
