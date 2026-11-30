package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class id9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public id9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(id9[] id9VarArr) {
        if (id9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[id9VarArr.length];
        for (int i = 0; i < id9VarArr.length; i++) {
            id9 id9Var = id9VarArr[i];
            id9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(id9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(id9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = id9Var.c.iterator();
                while (it.hasNext()) {
                    i00.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                rr.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
