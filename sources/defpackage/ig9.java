package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class ig9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public ig9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(ig9[] ig9VarArr) {
        if (ig9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[ig9VarArr.length];
        for (int i = 0; i < ig9VarArr.length; i++) {
            ig9 ig9Var = ig9VarArr[i];
            ig9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(ig9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(ig9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = ig9Var.c.iterator();
                while (it.hasNext()) {
                    h10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                es.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
