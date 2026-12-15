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
public final class lc7 extends FrameLayout implements ov7, xxb {
    public static final ic7 n;
    public static final ic7 r;
    public final int a;
    public final mf0 b;
    public final wva c;
    public final TextView d;
    public final ad0 e;
    public final zbb f;
    public TLObject h;

    static {
        int i = eyb.s6;
        n = new ic7(2131232244, i);
        r = new ic7(2131231947, i);
    }

    public lc7(Context context) {
        super(context);
        int i;
        this.a = glc.t0;
        this.e = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setEllipsizeByGradient(!ii6.a0);
        wvaVar.setImportantForAccessibility(2);
        gzb.W(wvaVar, eyb.y8, null);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wvaVar.setGravity(i);
        this.f = new zbb(this);
        wvaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        gzb.X(textView, eyb.s6, null);
        textView.setGravity(ii6.a0 ? 5 : 3);
        if (ii6.a0) {
            addView(mf0Var, j3f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(wvaVar, j3f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, j3f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(mf0Var, j3f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(wvaVar, j3f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, j3f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        ic7 ic7Var;
        this.h = tLObject;
        om a = this.f.a(tLObject, eyb.v0(null, eyb.t9, false), false);
        wva wvaVar = this.c;
        wvaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(tt5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            wvaVar.l(by2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            wvaVar.setTranslationY(bm.M(9.0f));
            return;
        }
        if (z) {
            ic7Var = r;
        } else {
            ic7Var = n;
        }
        textView.setText(TextUtils.concat(ic7Var.a(getContext(), null), ii6.O(i)));
        textView.setVisibility(0);
        wvaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == sv7.r5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, eyb.v0(null, eyb.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        sv7.f(this.a).b(this, sv7.r5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        sv7.f(this.a).n(this, sv7.r5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ii6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder m = o40.m(a0, " ");
            m.append((Object) textView.getText());
            a0 = m.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        zbb zbbVar = this.f;
        if (zbbVar != null) {
            try {
                om omVar = zbbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = eyb.v0(null, eyb.t9, false);
                    Integer num = omVar.G;
                    if (num != null && num.intValue() != v0) {
                        omVar.k(Integer.valueOf(v0));
                        wva wvaVar = this.c;
                        if (wvaVar != null) {
                            wvaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
