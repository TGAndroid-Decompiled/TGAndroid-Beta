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
public final class nj7 extends FrameLayout implements f38, e8c {
    public static final kj7 n;
    public static final kj7 r;
    public final int a;
    public final yg0 b;
    public final p5b c;
    public final TextView d;
    public final le0 e;
    public final rlb f;
    public TLObject h;

    static {
        int i = l8c.s6;
        n = new kj7(2131232249, i);
        r = new kj7(2131231952, i);
    }

    public nj7(Context context) {
        super(context);
        int i;
        this.a = hwc.w0;
        this.e = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setEllipsizeByGradient(!xo6.a0);
        p5bVar.setImportantForAccessibility(2);
        n9c.W(p5bVar, l8c.y8, null);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        p5bVar.setGravity(i);
        this.f = new rlb(this);
        p5bVar.setDrawablePadding(cn.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        n9c.X(textView, l8c.s6, null);
        textView.setGravity(xo6.a0 ? 5 : 3);
        if (xo6.a0) {
            addView(yg0Var, mgf.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(p5bVar, mgf.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, mgf.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(yg0Var, mgf.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(p5bVar, mgf.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, mgf.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        kj7 kj7Var;
        this.h = tLObject;
        pn a = this.f.a(tLObject, l8c.v0(null, l8c.t9, false), false);
        p5b p5bVar = this.c;
        p5bVar.i(a);
        if (tLObject != null) {
            le0 le0Var = this.e;
            le0Var.o(tLObject);
            this.b.m(xz5.m(this.a, 1, tLObject), "50_50", le0Var, tLObject);
            p5bVar.l(j03.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            p5bVar.setTranslationY(cn.M(9.0f));
            return;
        }
        if (z) {
            kj7Var = r;
        } else {
            kj7Var = n;
        }
        textView.setText(TextUtils.concat(kj7Var.a(getContext(), null), xo6.O(i)));
        textView.setVisibility(0);
        p5bVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == j38.v5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, l8c.v0(null, l8c.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        j38.f(this.a).b(this, j38.v5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        j38.f(this.a).n(this, j38.v5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = xo6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = y50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        rlb rlbVar = this.f;
        if (rlbVar != null) {
            try {
                pn pnVar = rlbVar.a;
                if (pnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = l8c.v0(null, l8c.t9, false);
                    Integer num = pnVar.J;
                    if (num != null && num.intValue() != v0) {
                        pnVar.k(Integer.valueOf(v0));
                        p5b p5bVar = this.c;
                        if (p5bVar != null) {
                            p5bVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
