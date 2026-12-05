package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class n6d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final o6d e;

    public n6d(o6d o6dVar, String str) {
        this.e = o6dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        o6d o6dVar = this.e;
        if (str != null) {
            if (e21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                io9.r(strArr[0], sb);
            }
            o6dVar.x = true;
            o6dVar.y = strArr[0];
            String str2 = strArr[1];
            o6dVar.E = str2;
            if (str2.equals("hls")) {
                o6dVar.I = true;
            }
            if (o6dVar.s) {
                o6dVar.i();
            }
            o6dVar.j(false, true);
            o6dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            o6dVar.h();
        }
    }
}
