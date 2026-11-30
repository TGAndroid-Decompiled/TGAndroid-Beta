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
public final class g77 extends FrameLayout implements ap7, hqb {
    public static final d77 n;
    public static final d77 r;
    public final int a;
    public final de0 b;
    public final qoa c;
    public final TextView d;
    public final rb0 e;
    public final q4b f;
    public TLObject h;

    static {
        int i = pqb.y6;
        n = new d77(2131232242, i);
        r = new d77(2131231946, i);
    }

    public g77(Context context) {
        super(context);
        int i;
        this.a = pdc.t0;
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(18.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setEllipsizeByGradient(!sc6.a0);
        qoaVar.setImportantForAccessibility(2);
        nrb.W(qoaVar, pqb.E8, null);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        qoaVar.setGravity(i);
        this.f = new q4b(this);
        qoaVar.setDrawablePadding(gl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        nrb.X(textView, pqb.y6, null);
        textView.setGravity(sc6.a0 ? 5 : 3);
        if (sc6.a0) {
            addView(de0Var, que.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(qoaVar, que.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, que.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(de0Var, que.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(qoaVar, que.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, que.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        d77 d77Var;
        this.h = tLObject;
        tl a = this.f.a(tLObject, pqb.w0(null, pqb.z9, false), false);
        qoa qoaVar = this.c;
        qoaVar.i(a);
        if (tLObject != null) {
            rb0 rb0Var = this.e;
            rb0Var.o(tLObject);
            this.b.n(io5.m(this.a, 1, tLObject), "50_50", rb0Var, tLObject);
            qoaVar.l(uv2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            qoaVar.setTranslationY(gl.M(9.0f));
            return;
        }
        if (z) {
            d77Var = r;
        } else {
            d77Var = n;
        }
        textView.setText(TextUtils.concat(d77Var.a(getContext(), null), sc6.O(i)));
        textView.setVisibility(0);
        qoaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == ep7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, pqb.w0(null, pqb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ep7.f(this.a).b(this, ep7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ep7.f(this.a).n(this, ep7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = sc6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        q4b q4bVar = this.f;
        if (q4bVar != null) {
            try {
                tl tlVar = q4bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = pqb.w0(null, pqb.z9, false);
                    Integer num = tlVar.G;
                    if (num != null && num.intValue() != w0) {
                        tlVar.k(Integer.valueOf(w0));
                        qoa qoaVar = this.c;
                        if (qoaVar != null) {
                            qoaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
