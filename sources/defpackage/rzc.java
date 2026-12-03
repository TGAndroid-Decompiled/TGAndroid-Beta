package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class rzc extends FrameLayout {
    public final rtb a;
    public final FrameLayout b;
    public final oc0 c;
    public final af0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final qzc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public rzc(rtb rtbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new oc0((rtb) null);
        this.a = rtbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, sye.c(-1.0f, -1));
        int i = wtb.a7;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(i, rtbVar);
        int i2 = wtb.i6;
        eg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i2, rtbVar)), ol.M(32.0f), ol.M(32.0f));
        qub M = uub.M(i);
        qub p = uub.p(i, i2);
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, rtbVar);
        d5f.b(this, 0.02f, 1.2f);
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        frameLayout.addView(af0Var, sye.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.G6, rtbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ol.o());
        frameLayout.addView(textView, sye.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        qzc qzcVar = new qzc(this, context);
        this.h = qzcVar;
        frameLayout.addView(qzcVar, sye.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232036);
        uub.s(imageView, wtb.D6, rtbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new jg(this, rtbVar, runnable, runnable2, (byte) 20));
    }

    public final void a(String str, TLRPC.User user) {
        long j;
        boolean z;
        TLRPC.User user2 = this.r;
        long j2 = 0;
        if (user2 == null) {
            j = 0;
        } else {
            j = user2.id;
        }
        if (user != null) {
            j2 = user.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        qzc qzcVar = this.h;
        af0 af0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            oc0 oc0Var = this.c;
            oc0Var.q(user4);
            af0Var.g(this.r, oc0Var);
            textView.setText(lhc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                qzcVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            qzcVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = wtb.K(ol.M(34.0f), -1);
                this.e = K;
                uub.x(af0Var, K, wtb.Fi, this.a, PorterDuff.Mode.SRC_IN);
            }
            af0Var.setImageDrawable(new po2(this.e, getContext().getResources().getDrawable(2131231836).mutate()));
            textView.setText(of6.M0(2131742735, null));
            qzcVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            qzcVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qzc qzcVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qzcVar.getLayoutParams();
        int ceil = ((int) Math.ceil(qzcVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
