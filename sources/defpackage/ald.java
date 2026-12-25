package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class ald extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final bld e;

    public ald(bld bldVar, String str) {
        this.e = bldVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ald.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        bld bldVar = this.e;
        if (str != null) {
            if (e41.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                hd9.r(strArr[0], sb);
            }
            bldVar.x = true;
            bldVar.y = strArr[0];
            String str2 = strArr[1];
            bldVar.H = str2;
            if (str2.equals("hls")) {
                bldVar.L = true;
            }
            if (bldVar.s) {
                bldVar.i();
            }
            bldVar.j(false, true);
            bldVar.j0.d(true, true);
        } else if (!isCancelled()) {
            bldVar.h();
        }
    }
}
