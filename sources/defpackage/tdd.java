package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.Log;
public final class tdd extends ke9 {
    public final Context a;
    public final r35 b;

    public tdd(defpackage.r35 r2, android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tdd.<init>(r35, android.content.Context):void");
    }

    @Override
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = s35.a;
        r35 r35Var = this.b;
        Context context = this.a;
        int c = r35Var.c(context, i2);
        int i3 = l45.e;
        if (c != 1 && c != 2 && c != 3 && c != 9) {
            return;
        }
        Intent a = r35Var.a(c, context, "n");
        if (a == null) {
            activity = null;
        } else {
            activity = PendingIntent.getActivity(context, 0, a, 201326592);
        }
        r35Var.g(context, c, activity);
    }
}
