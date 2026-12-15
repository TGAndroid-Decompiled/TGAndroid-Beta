package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.AsyncTask;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ib extends FrameLayout {
    public final gb E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public rd M;
    public ut N;
    public ut O;
    public AsyncTask P;
    public final br5 a;
    public boolean b;
    public final tv9 c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final tv9 h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final n82 w;
    public final za x;
    public final ArrayList y;

    public ib(Activity activity) {
        super(activity);
        int i = wkc.t0;
        this.y = new ArrayList();
        this.K = 0.0f;
        setWillNotDraw(false);
        int i2 = wkc.t0;
        c cVar = new c(this, (byte) 5);
        xa xaVar = new xa(this);
        br5 br5Var = new br5((rxb) null);
        this.a = br5Var;
        za zaVar = new za(this, activity, i2, cVar, xaVar, br5Var);
        this.x = zaVar;
        zaVar.h3.r = false;
        zaVar.setOverScrollMode(2);
        zaVar.setPadding(0, 0, 0, 0);
        addView(zaVar, x2f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        tv9 W = vxb.W(this.H, this.J, 15, 15);
        this.c = W;
        frameLayout2.setBackground(W);
        h9f.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, x2f.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, x2f.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        h9f.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232113);
        tv9 W2 = vxb.W(0, 0, 6, 6);
        this.h = W2;
        imageView2.setBackground(W2);
        frameLayout2.addView(imageView2, x2f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, x2f.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, x2f.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, x2f.t(-1, -2, 55, 0, 0, 0, 0));
        this.E = new gb(null, i, new c1(this, (byte) 6));
        this.w = new n82(activity, (byte) 1);
        int i3 = vxb.yl;
        c(vxb.v0(null, i3, false), bm.B(vxb.v0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(xa7 xa7Var) {
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = xa7Var.v;
        if (charSequence != null && charSequence.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xa7Var.v);
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                String url = uRLSpan.getURL();
                if (url != null && !url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$")) {
                    return url;
                }
            }
            return null;
        }
        return null;
    }

    public static void b(android.content.Context r15, java.lang.String r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib.b(android.content.Context, java.lang.String):void");
    }

    public final void c(int i, int i2) {
        float f;
        if (this.F != i) {
            this.F = i;
            invalidate();
        }
        this.I = i2;
        if (bm.B(i) >= 0.721f) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.H = hp2.f(bm.U1(0.05f, 0.12f, f), i, i2);
        this.G = i;
        this.J = hp2.f(bm.U1(0.12f, 0.22f, f), i, i2);
        int i3 = this.H;
        tv9 tv9Var = this.c;
        vxb.F1(tv9Var, i3, false);
        vxb.F1(tv9Var, this.J, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(vxb.p1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        vxb.F1(this.h, vxb.p1(1.5f, this.J), true);
        int s = vxb.s(i, vxb.p1(0.05f, i2));
        int s2 = vxb.s(i, vxb.p1(0.55f, i2));
        br5 br5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) br5Var.b;
        ((SparseIntArray) br5Var.b).put(vxb.X5, this.G);
        sparseIntArray.put(vxb.A6, i2);
        sparseIntArray.put(vxb.Y6, s);
        sparseIntArray.put(vxb.Z6, s2);
        sparseIntArray.put(vxb.A8, vxb.p1(0.2f, i2));
        sparseIntArray.put(vxb.c6, vxb.p1(bm.U1(0.05f, 0.12f, f), i2));
        this.x.m1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.K);
        canvas.drawColor(this.G);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.K < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.E;
        if (gbVar != null && this.L) {
            gbVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gb gbVar = this.E;
        if (gbVar != null) {
            gbVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.P;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.P = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            za zaVar = this.x;
            zaVar.h3.O(true);
            if (z != (!arrayList.isEmpty())) {
                zaVar.g3.g1(0, 0);
                return;
            }
            return;
        }
        vo5 vo5Var = new vo5(new va((byte) 0, this, z));
        String str3 = v4a.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.P = vo5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        int i;
        if (Math.abs(this.K - f) > 1.0E-4f) {
            this.K = f;
            if (f <= 1.0E-4f) {
                i = 4;
            } else {
                i = 0;
            }
            if (getImportantForAccessibility() != i) {
                setImportantForAccessibility(i);
            }
            invalidate();
        }
    }

    public void setOpened(boolean z) {
        boolean z2;
        gb gbVar = this.E;
        if (z && gbVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        if (z2) {
            gbVar.a();
        }
    }
}
