package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class vi9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public vi9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(vi9[] vi9VarArr) {
        if (vi9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[vi9VarArr.length];
        for (int i = 0; i < vi9VarArr.length; i++) {
            vi9 vi9Var = vi9VarArr[i];
            vi9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(vi9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(vi9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = vi9Var.c.iterator();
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
