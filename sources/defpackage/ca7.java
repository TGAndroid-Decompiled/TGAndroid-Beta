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
public final class ca7 extends FrameLayout implements as7, ptb {
    public static final z97 n;
    public static final z97 r;
    public final int a;
    public final af0 b;
    public final ura c;
    public final TextView d;
    public final oc0 e;
    public final v7b f;
    public TLObject h;

    static {
        int i = xtb.y6;
        n = new z97(2131232242, i);
        r = new z97(2131231946, i);
    }

    public ca7(Context context) {
        super(context);
        int i;
        this.a = ygc.t0;
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(!pf6.a0);
        uraVar.setImportantForAccessibility(2);
        vub.W(uraVar, xtb.E8, null);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        uraVar.setGravity(i);
        this.f = new v7b(this);
        uraVar.setDrawablePadding(ol.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        vub.X(textView, xtb.y6, null);
        textView.setGravity(pf6.a0 ? 5 : 3);
        if (pf6.a0) {
            addView(af0Var, tye.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(uraVar, tye.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, tye.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(af0Var, tye.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(uraVar, tye.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, tye.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        z97 z97Var;
        this.h = tLObject;
        bm a = this.f.a(tLObject, xtb.w0(null, xtb.z9, false), false);
        ura uraVar = this.c;
        uraVar.i(a);
        if (tLObject != null) {
            oc0 oc0Var = this.e;
            oc0Var.o(tLObject);
            this.b.n(dr5.m(this.a, 1, tLObject), "50_50", oc0Var, tLObject);
            uraVar.l(ix2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            uraVar.setTranslationY(ol.M(9.0f));
            return;
        }
        if (z) {
            z97Var = r;
        } else {
            z97Var = n;
        }
        textView.setText(TextUtils.concat(z97Var.a(getContext(), null), pf6.O(i)));
        textView.setVisibility(0);
        uraVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == es7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, xtb.w0(null, xtb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        es7.f(this.a).b(this, es7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        es7.f(this.a).n(this, es7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = pf6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = z00.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        v7b v7bVar = this.f;
        if (v7bVar != null) {
            try {
                bm bmVar = v7bVar.a;
                if (bmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = xtb.w0(null, xtb.z9, false);
                    Integer num = bmVar.G;
                    if (num != null && num.intValue() != w0) {
                        bmVar.k(Integer.valueOf(w0));
                        ura uraVar = this.c;
                        if (uraVar != null) {
                            uraVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
