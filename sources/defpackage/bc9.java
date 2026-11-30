package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class bc9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public bc9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(bc9[] bc9VarArr) {
        if (bc9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bc9VarArr.length];
        for (int i = 0; i < bc9VarArr.length; i++) {
            bc9 bc9Var = bc9VarArr[i];
            bc9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(bc9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(bc9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = bc9Var.c.iterator();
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
