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
public final class ba7 extends FrameLayout implements zr7, otb {
    public static final y97 n;
    public static final y97 r;
    public final int a;
    public final af0 b;
    public final tra c;
    public final TextView d;
    public final oc0 e;
    public final u7b f;
    public TLObject h;

    static {
        int i = wtb.y6;
        n = new y97(2131232242, i);
        r = new y97(2131231946, i);
    }

    public ba7(Context context) {
        super(context);
        int i;
        this.a = xgc.t0;
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(16);
        traVar.setEllipsizeByGradient(!of6.a0);
        traVar.setImportantForAccessibility(2);
        uub.W(traVar, wtb.E8, null);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        traVar.setGravity(i);
        this.f = new u7b(this);
        traVar.setDrawablePadding(ol.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        uub.X(textView, wtb.y6, null);
        textView.setGravity(of6.a0 ? 5 : 3);
        if (of6.a0) {
            addView(af0Var, sye.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(traVar, sye.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, sye.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(af0Var, sye.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(traVar, sye.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, sye.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        y97 y97Var;
        this.h = tLObject;
        bm a = this.f.a(tLObject, wtb.w0(null, wtb.z9, false), false);
        tra traVar = this.c;
        traVar.i(a);
        if (tLObject != null) {
            oc0 oc0Var = this.e;
            oc0Var.o(tLObject);
            this.b.n(cr5.m(this.a, 1, tLObject), "50_50", oc0Var, tLObject);
            traVar.l(ix2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            traVar.setTranslationY(ol.M(9.0f));
            return;
        }
        if (z) {
            y97Var = r;
        } else {
            y97Var = n;
        }
        textView.setText(TextUtils.concat(y97Var.a(getContext(), null), of6.O(i)));
        textView.setVisibility(0);
        traVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == ds7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, wtb.w0(null, wtb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ds7.f(this.a).b(this, ds7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ds7.f(this.a).n(this, ds7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = of6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        u7b u7bVar = this.f;
        if (u7bVar != null) {
            try {
                bm bmVar = u7bVar.a;
                if (bmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = wtb.w0(null, wtb.z9, false);
                    Integer num = bmVar.G;
                    if (num != null && num.intValue() != w0) {
                        bmVar.k(Integer.valueOf(w0));
                        tra traVar = this.c;
                        if (traVar != null) {
                            traVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
