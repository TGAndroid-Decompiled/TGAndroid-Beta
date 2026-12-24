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
    public final gb H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public se P;
    public wu Q;
    public wu R;
    public AsyncTask S;
    public final fx5 a;
    public boolean b;
    public final l4a c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final l4a h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final na2 w;
    public final za x;
    public final ArrayList y;

    public ib(Activity activity) {
        super(activity);
        int i = hwc.w0;
        this.y = new ArrayList();
        this.N = 0.0f;
        setWillNotDraw(false);
        int i2 = hwc.w0;
        c cVar = new c(this, (byte) 5);
        xa xaVar = new xa(this);
        fx5 fx5Var = new fx5((h8c) null);
        this.a = fx5Var;
        za zaVar = new za(this, activity, i2, cVar, xaVar, fx5Var);
        this.x = zaVar;
        zaVar.j3.r = false;
        zaVar.setOverScrollMode(2);
        zaVar.setPadding(0, 0, 0, 0);
        addView(zaVar, mgf.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        l4a X = l8c.X(this.K, this.M, 15, 15);
        this.c = X;
        frameLayout2.setBackground(X);
        anf.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, mgf.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, mgf.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        anf.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232118);
        l4a X2 = l8c.X(0, 0, 6, 6);
        this.h = X2;
        imageView2.setBackground(X2);
        frameLayout2.addView(imageView2, mgf.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, mgf.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, mgf.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, mgf.t(-1, -2, 55, 0, 0, 0, 0));
        this.H = new gb(null, i, new b1(this, (byte) 6));
        this.w = new na2(activity, (byte) 1);
        int i3 = l8c.yl;
        c(l8c.v0(null, i3, false), cn.B(l8c.v0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(fi7 fi7Var) {
        TLRPC.Message message = fi7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = fi7Var.v;
        if (charSequence != null && charSequence.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi7Var.v);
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
        if (this.I != i) {
            this.I = i;
            invalidate();
        }
        this.L = i2;
        if (cn.B(i) >= 0.721f) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.K = or2.f(cn.V1(0.05f, 0.12f, f), i, i2);
        this.J = i;
        this.M = or2.f(cn.V1(0.12f, 0.22f, f), i, i2);
        int i3 = this.K;
        l4a l4aVar = this.c;
        l8c.G1(l4aVar, i3, false);
        l8c.G1(l4aVar, this.M, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(l8c.q1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        l8c.G1(this.h, l8c.q1(1.5f, this.M), true);
        int s = l8c.s(i, l8c.q1(0.05f, i2));
        int s2 = l8c.s(i, l8c.q1(0.55f, i2));
        fx5 fx5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) fx5Var.b;
        ((SparseIntArray) fx5Var.b).put(l8c.X5, this.J);
        sparseIntArray.put(l8c.A6, i2);
        sparseIntArray.put(l8c.Y6, s);
        sparseIntArray.put(l8c.Z6, s2);
        sparseIntArray.put(l8c.A8, l8c.q1(0.2f, i2));
        sparseIntArray.put(l8c.c6, l8c.q1(cn.V1(0.05f, 0.12f, f), i2));
        this.x.n1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.N);
        canvas.drawColor(this.J);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.H;
        if (gbVar != null && this.O) {
            gbVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gb gbVar = this.H;
        if (gbVar != null) {
            gbVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.S;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            za zaVar = this.x;
            zaVar.j3.O(true);
            if (z != (!arrayList.isEmpty())) {
                zaVar.i3.g1(0, 0);
                return;
            }
            return;
        }
        zu5 zu5Var = new zu5(new va((byte) 0, this, z));
        String str3 = hea.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.S = zu5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        int i;
        if (Math.abs(this.N - f) > 1.0E-4f) {
            this.N = f;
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
        gb gbVar = this.H;
        if (z && gbVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = z2;
        if (z2) {
            gbVar.a();
        }
    }
}
