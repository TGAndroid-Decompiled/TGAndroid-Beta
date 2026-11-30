package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i87 extends FrameLayout implements hq7, qrb {
    public static final f87 n;
    public static final f87 r;
    public final int a;
    public final de0 b;
    public final xpa c;
    public final TextView d;
    public final rb0 e;
    public final w5b f;
    public TLObject h;

    static {
        int i = xrb.y6;
        n = new f87(2131232242, i);
        r = new f87(2131231946, i);
    }

    public i87(Context context) {
        super(context);
        int i;
        this.a = wec.t0;
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(18.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setEllipsizeByGradient(!xd6.a0);
        xpaVar.setImportantForAccessibility(2);
        vsb.W(xpaVar, xrb.E8, null);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xpaVar.setGravity(i);
        this.f = new w5b(this);
        xpaVar.setDrawablePadding(hl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        vsb.X(textView, xrb.y6, null);
        textView.setGravity(xd6.a0 ? 5 : 3);
        if (xd6.a0) {
            addView(de0Var, rwe.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(xpaVar, rwe.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, rwe.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(de0Var, rwe.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(xpaVar, rwe.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, rwe.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        f87 f87Var;
        this.h = tLObject;
        ul a = this.f.a(tLObject, xrb.w0(null, xrb.z9, false), false);
        xpa xpaVar = this.c;
        xpaVar.i(a);
        if (tLObject != null) {
            rb0 rb0Var = this.e;
            rb0Var.o(tLObject);
            this.b.n(mp5.m(this.a, 1, tLObject), "50_50", rb0Var, tLObject);
            xpaVar.l(wv2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            xpaVar.setTranslationY(hl.M(9.0f));
            return;
        }
        if (z) {
            f87Var = r;
        } else {
            f87Var = n;
        }
        textView.setText(TextUtils.concat(f87Var.a(getContext(), null), xd6.O(i)));
        textView.setVisibility(0);
        xpaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == lq7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, xrb.w0(null, xrb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        lq7.f(this.a).b(this, lq7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        lq7.f(this.a).n(this, lq7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = xd6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = b00.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        w5b w5bVar = this.f;
        if (w5bVar != null) {
            try {
                ul ulVar = w5bVar.a;
                if (ulVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = xrb.w0(null, xrb.z9, false);
                    Integer num = ulVar.G;
                    if (num != null && num.intValue() != w0) {
                        ulVar.k(Integer.valueOf(w0));
                        xpa xpaVar = this.c;
                        if (xpaVar != null) {
                            xpaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
