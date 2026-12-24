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
public final class od7 extends FrameLayout implements tw7, h0c {
    public static final ld7 n;
    public static final ld7 r;
    public final int a;
    public final mf0 b;
    public final xxa c;
    public final TextView d;
    public final ad0 e;
    public final vdb f;
    public TLObject h;

    static {
        int i = p0c.s6;
        n = new ld7(2131232248, i);
        r = new ld7(2131231951, i);
    }

    public od7(Context context) {
        super(context);
        int i;
        this.a = znc.t0;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setEllipsizeByGradient(!wi6.a0);
        xxaVar.setImportantForAccessibility(2);
        r1c.W(xxaVar, p0c.y8, null);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xxaVar.setGravity(i);
        this.f = new vdb(this);
        xxaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        r1c.X(textView, p0c.s6, null);
        textView.setGravity(wi6.a0 ? 5 : 3);
        if (wi6.a0) {
            addView(mf0Var, n6f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(xxaVar, n6f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, n6f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(mf0Var, n6f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(xxaVar, n6f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, n6f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        ld7 ld7Var;
        this.h = tLObject;
        om a = this.f.a(tLObject, p0c.v0(null, p0c.t9, false), false);
        xxa xxaVar = this.c;
        xxaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(gu5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            xxaVar.l(yx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            xxaVar.setTranslationY(bm.M(9.0f));
            return;
        }
        if (z) {
            ld7Var = r;
        } else {
            ld7Var = n;
        }
        textView.setText(TextUtils.concat(ld7Var.a(getContext(), null), wi6.O(i)));
        textView.setVisibility(0);
        xxaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == xw7.u5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, p0c.v0(null, p0c.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        xw7.f(this.a).b(this, xw7.u5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        xw7.f(this.a).n(this, xw7.u5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = wi6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        vdb vdbVar = this.f;
        if (vdbVar != null) {
            try {
                om omVar = vdbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = p0c.v0(null, p0c.t9, false);
                    Integer num = omVar.G;
                    if (num != null && num.intValue() != v0) {
                        omVar.k(Integer.valueOf(v0));
                        xxa xxaVar = this.c;
                        if (xxaVar != null) {
                            xxaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
