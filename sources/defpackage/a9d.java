package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class a9d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final b9d e;

    public a9d(b9d b9dVar, String str) {
        this.e = b9dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        b9d b9dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                ms9.r(strArr[0], sb);
            }
            b9dVar.x = true;
            b9dVar.y = strArr[0];
            String str2 = strArr[1];
            b9dVar.E = str2;
            if (str2.equals("hls")) {
                b9dVar.I = true;
            }
            if (b9dVar.s) {
                b9dVar.i();
            }
            b9dVar.j(false, true);
            b9dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            b9dVar.h();
        }
    }
}
