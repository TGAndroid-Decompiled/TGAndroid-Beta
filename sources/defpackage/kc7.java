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
public final class kc7 extends FrameLayout implements nv7, vxb {
    public static final hc7 n;
    public static final hc7 r;
    public final int a;
    public final mf0 b;
    public final vva c;
    public final TextView d;
    public final ad0 e;
    public final ybb f;
    public TLObject h;

    static {
        int i = cyb.s6;
        n = new hc7(2131232244, i);
        r = new hc7(2131231947, i);
    }

    public kc7(Context context) {
        super(context);
        int i;
        this.a = dlc.t0;
        this.e = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        vvaVar.setTextSize(16);
        vvaVar.setEllipsizeByGradient(!hi6.a0);
        vvaVar.setImportantForAccessibility(2);
        ezb.W(vvaVar, cyb.y8, null);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vvaVar.setGravity(i);
        this.f = new ybb(this);
        vvaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        ezb.X(textView, cyb.s6, null);
        textView.setGravity(hi6.a0 ? 5 : 3);
        if (hi6.a0) {
            addView(mf0Var, h3f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(vvaVar, h3f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, h3f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(mf0Var, h3f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(vvaVar, h3f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, h3f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        hc7 hc7Var;
        this.h = tLObject;
        om a = this.f.a(tLObject, cyb.v0(null, cyb.t9, false), false);
        vva vvaVar = this.c;
        vvaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(st5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            vvaVar.l(by2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            vvaVar.setTranslationY(bm.M(9.0f));
            return;
        }
        if (z) {
            hc7Var = r;
        } else {
            hc7Var = n;
        }
        textView.setText(TextUtils.concat(hc7Var.a(getContext(), null), hi6.O(i)));
        textView.setVisibility(0);
        vvaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == rv7.r5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, cyb.v0(null, cyb.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        rv7.f(this.a).b(this, rv7.r5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        rv7.f(this.a).n(this, rv7.r5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = hi6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        ybb ybbVar = this.f;
        if (ybbVar != null) {
            try {
                om omVar = ybbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = cyb.v0(null, cyb.t9, false);
                    Integer num = omVar.G;
                    if (num != null && num.intValue() != v0) {
                        omVar.k(Integer.valueOf(v0));
                        vva vvaVar = this.c;
                        if (vvaVar != null) {
                            vvaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
