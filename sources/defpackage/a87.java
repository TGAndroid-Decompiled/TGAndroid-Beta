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
public final class a87 extends FrameLayout implements kp7, tqb {
    public static final x77 n;
    public static final x77 r;
    public final int a;
    public final df0 b;
    public final yoa c;
    public final TextView d;
    public final rc0 e;
    public final w4b f;
    public TLObject h;

    static {
        int i = brb.y6;
        n = new x77(2131232240, i);
        r = new x77(2131231944, i);
    }

    public a87(Context context) {
        super(context);
        int i;
        this.a = aec.t0;
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(18.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setEllipsizeByGradient(!nd6.a0);
        yoaVar.setImportantForAccessibility(2);
        asb.W(yoaVar, brb.E8, null);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yoaVar.setGravity(i);
        this.f = new w4b(this);
        yoaVar.setDrawablePadding(hm.L(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        asb.X(textView, brb.y6, null);
        textView.setGravity(nd6.a0 ? 5 : 3);
        if (nd6.a0) {
            addView(df0Var, dve.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(yoaVar, dve.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, dve.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(df0Var, dve.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(yoaVar, dve.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, dve.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        x77 x77Var;
        this.h = tLObject;
        um a = this.f.a(tLObject, brb.w0(null, brb.z9, false), false);
        yoa yoaVar = this.c;
        yoaVar.i(a);
        if (tLObject != null) {
            rc0 rc0Var = this.e;
            rc0Var.o(tLObject);
            this.b.n(ep5.m(this.a, 1, tLObject), "50_50", rc0Var, tLObject);
            yoaVar.l(rw2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            yoaVar.setTranslationY(hm.L(9.0f));
            return;
        }
        if (z) {
            x77Var = r;
        } else {
            x77Var = n;
        }
        textView.setText(TextUtils.concat(x77Var.a(getContext(), null), nd6.O(i)));
        textView.setVisibility(0);
        yoaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == op7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, brb.w0(null, brb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        op7.f(this.a).b(this, op7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        op7.f(this.a).n(this, op7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = nd6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = b10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        w4b w4bVar = this.f;
        if (w4bVar != null) {
            try {
                um umVar = w4bVar.a;
                if (umVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = brb.w0(null, brb.z9, false);
                    Integer num = umVar.G;
                    if (num != null && num.intValue() != w0) {
                        umVar.k(Integer.valueOf(w0));
                        yoa yoaVar = this.c;
                        if (yoaVar != null) {
                            yoaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
