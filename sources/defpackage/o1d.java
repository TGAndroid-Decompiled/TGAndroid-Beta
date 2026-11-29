package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class o1d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final p1d e;

    public o1d(p1d p1dVar, String str) {
        this.e = p1dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        p1d p1dVar = this.e;
        if (str != null) {
            if (f21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                mk9.s(strArr[0], sb);
            }
            p1dVar.x = true;
            p1dVar.y = strArr[0];
            String str2 = strArr[1];
            p1dVar.E = str2;
            if (str2.equals("hls")) {
                p1dVar.I = true;
            }
            if (p1dVar.s) {
                p1dVar.i();
            }
            p1dVar.j(false, true);
            p1dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            p1dVar.h();
        }
    }
}
