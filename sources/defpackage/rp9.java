package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class rp9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public rp9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(rp9[] rp9VarArr) {
        if (rp9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[rp9VarArr.length];
        for (int i = 0; i < rp9VarArr.length; i++) {
            rp9 rp9Var = rp9VarArr[i];
            rp9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(rp9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(rp9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = rp9Var.c.iterator();
                while (it.hasNext()) {
                    a20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ud.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
