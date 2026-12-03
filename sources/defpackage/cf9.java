package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class cf9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public cf9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(cf9[] cf9VarArr) {
        if (cf9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[cf9VarArr.length];
        for (int i = 0; i < cf9VarArr.length; i++) {
            cf9 cf9Var = cf9VarArr[i];
            cf9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(cf9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(cf9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = cf9Var.c.iterator();
                while (it.hasNext()) {
                    g10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ds.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
