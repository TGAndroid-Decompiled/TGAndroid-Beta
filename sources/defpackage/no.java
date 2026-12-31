package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class no extends View {
    public final byte a;
    public final byte b;
    public final byte c;
    public int d;
    public final ArrayList e;
    public float f;
    public float h;
    public Integer n;

    public no(Context context) {
        super(context);
        this.e = new ArrayList();
        this.a = (byte) 20;
        this.b = (byte) 60;
        this.c = (byte) 60;
    }

    public final void a(p99 p99Var) {
        blb blbVar;
        blb blbVar2;
        TLRPC.Document document;
        en l;
        String W;
        if (p99Var.f != null) {
            blbVar = (blb) cw6.e0(zhf.w0).r.get(p99Var.f);
        } else {
            blbVar = null;
        }
        if (blbVar == null) {
            document = en.e(zhf.w0, p99Var.g);
            if (document != null && (W = z77.W(document, null, null)) != null) {
                blbVar = (blb) cw6.e0(zhf.w0).r.get(W);
            }
            blbVar2 = blbVar;
        } else {
            blbVar2 = blbVar;
            document = null;
        }
        ArrayList arrayList = this.e;
        if (document == null) {
            if (blbVar2 != null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this);
                int i = this.d;
                this.d = i + 1;
                imageReceiver.y1 = Integer.toString(i);
                tq5 c = tq5.c(blbVar2.around_animation);
                StringBuilder sb = new StringBuilder();
                byte b = this.b;
                sb.append((int) b);
                sb.append("_");
                sb.append((int) b);
                sb.append("_nolimit");
                imageReceiver.b0(c, sb.toString(), null, "tgs", blbVar2, 1);
                imageReceiver.L(0);
                imageReceiver.H();
                arrayList.add(imageReceiver);
                invalidate();
                return;
            }
            l = en.m(2, p99Var.g, null, zhf.w0);
        } else {
            l = en.l(2, zhf.w0, document);
        }
        if (this.n != null) {
            l.setColorFilter(new PorterDuffColorFilter(this.n.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        gn a = gn.a(l, false, !l.c());
        a.f(this);
        arrayList.add(a);
        invalidate();
    }

    public final void b(float f, float f2) {
        setTranslationX(f - (getMeasuredWidth() / 2.0f));
        float measuredHeight = f2 - (getMeasuredHeight() / 2.0f);
        this.f = measuredHeight;
        setTranslationY(measuredHeight + this.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(this.c);
        int M2 = pm.M(this.b);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                Object obj = arrayList.get(i);
                if (obj instanceof ImageReceiver) {
                    ImageReceiver imageReceiver = (ImageReceiver) obj;
                    float f = M2;
                    imageReceiver.g0((getMeasuredWidth() - M2) / 2.0f, (getMeasuredHeight() - M2) / 2.0f, f, f);
                    imageReceiver.g(canvas);
                } else if (obj instanceof gn) {
                    gn gnVar = (gn) obj;
                    gnVar.e((int) ((getMeasuredWidth() - M) / 2.0f), (int) ((getMeasuredHeight() - M) / 2.0f), (int) ((getMeasuredWidth() + M) / 2.0f), (int) ((getMeasuredHeight() + M) / 2.0f));
                    gnVar.b(canvas);
                    if (gnVar.c()) {
                        gnVar.d(this);
                        arrayList.remove(gnVar);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (obj instanceof ImageReceiver) {
                    ((ImageReceiver) obj).J();
                } else if (obj instanceof gn) {
                    ((gn) obj).d(this);
                }
            }
        }
        arrayList.clear();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        byte b2 = this.b;
        int max = Math.max((int) b, (int) b2);
        byte b3 = this.c;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(Math.max((int) b3, max)), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(Math.max((int) b3, Math.max((int) b, (int) b2))), 1073741824));
    }

    public void setColor(int i) {
        this.n = Integer.valueOf(i);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY);
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                Object obj = arrayList.get(i2);
                if (obj instanceof ImageReceiver) {
                    ((ImageReceiver) obj).r1 = porterDuffColorFilter;
                } else if (obj instanceof gn) {
                    ((gn) obj).a.setColorFilter(porterDuffColorFilter2);
                }
                i2++;
            } else {
                return;
            }
        }
    }
}
