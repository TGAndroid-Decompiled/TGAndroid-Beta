package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class o7d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final p7d e;

    public o7d(p7d p7dVar, String str) {
        this.e = p7dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        p7d p7dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                op9.s(strArr[0], sb);
            }
            p7dVar.x = true;
            p7dVar.y = strArr[0];
            String str2 = strArr[1];
            p7dVar.E = str2;
            if (str2.equals("hls")) {
                p7dVar.I = true;
            }
            if (p7dVar.s) {
                p7dVar.i();
            }
            p7dVar.j(false, true);
            p7dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            p7dVar.h();
        }
    }
}
