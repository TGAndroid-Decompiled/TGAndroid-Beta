package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class nh9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public nh9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(nh9[] nh9VarArr) {
        if (nh9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[nh9VarArr.length];
        for (int i = 0; i < nh9VarArr.length; i++) {
            nh9 nh9Var = nh9VarArr[i];
            nh9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(nh9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(nh9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = nh9Var.c.iterator();
                while (it.hasNext()) {
                    q10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                sd.t(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
