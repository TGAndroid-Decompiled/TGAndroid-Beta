package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class uzf extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final vzf e;

    public uzf(vzf vzfVar, String str) {
        this.e = vzfVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uzf.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        vzf vzfVar = this.e;
        if (str != null) {
            if (z21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                y69.r(strArr[0], sb);
            }
            vzfVar.x = true;
            vzfVar.y = strArr[0];
            String str2 = strArr[1];
            vzfVar.H = str2;
            if (str2.equals("hls")) {
                vzfVar.L = true;
            }
            if (vzfVar.s) {
                vzfVar.i();
            }
            vzfVar.j(false, true);
            vzfVar.j0.d(true, true);
        } else if (!isCancelled()) {
            vzfVar.h();
        }
    }
}
