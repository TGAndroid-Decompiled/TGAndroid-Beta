package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class ii2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public j5 d;
    public Paint e;
    public RectF f;
    public xo6 g;
    public xo6 h;
    public boolean i;

    @Override
    public final int getCount() {
        if (this.i) {
            return 1;
        }
        return this.a.size() + 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final RemoteViews getLoadingView() {
        return null;
    }

    @Override
    public final android.widget.RemoteViews getViewAt(int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii2.getViewAt(int):android.widget.RemoteViews");
    }

    @Override
    public final int getViewTypeCount() {
        return 2;
    }

    @Override
    public final boolean hasStableIds() {
        return true;
    }

    @Override
    public final void onCreate() {
        a.v();
    }

    @Override
    public final void onDataSetChanged() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        xo6 xo6Var = this.h;
        xo6Var.b();
        j5 j5Var = this.d;
        if (j5Var != null) {
            int i = j5Var.a;
            if (b6f.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xo6 xo6Var2 = new xo6();
                xl7 b0 = xl7.b0(i);
                int i2 = this.c;
                xo6 xo6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                b0.a.b(new el7(b0, i2, arrayList, 0, xo6Var3, xo6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    b0.p(e, true);
                }
                gj7.w1(i).q4(arrayList2, true);
                gj7.w1(i).j4(arrayList3, true);
                xo6Var.b();
                int m = xo6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    xo6Var.k(xo6Var2.j(i3), new xa7(j5Var.a, (TLRPC.Message) xo6Var2.n(i3), (xo6) null, (xo6) null, false, true));
                }
            }
        }
    }

    @Override
    public final void onDestroy() {
    }
}
