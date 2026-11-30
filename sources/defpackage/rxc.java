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
public final class rxc extends FrameLayout {
    public final trb a;
    public final FrameLayout b;
    public final rb0 c;
    public final de0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final qxc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public rxc(trb trbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new rb0((trb) null);
        this.a = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, rwe.c(-1.0f, -1));
        int i = xrb.a7;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(i, trbVar);
        int i2 = xrb.i6;
        hf0 Z = xrb.Z(v0, xrb.v(v02, xrb.v0(i2, trbVar)), hl.M(32.0f), hl.M(32.0f));
        rsb M = vsb.M(i);
        rsb p = vsb.p(i, i2);
        frameLayout.setBackground(Z);
        vsb.j(frameLayout, Z, M, p, trbVar);
        c3f.b(this, 0.02f, 1.2f);
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(hl.M(18.0f));
        frameLayout.addView(de0Var, rwe.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, xrb.G6, trbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hl.o());
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        qxc qxcVar = new qxc(this, context);
        this.h = qxcVar;
        frameLayout.addView(qxcVar, rwe.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232036);
        vsb.s(imageView, xrb.D6, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new cg(this, trbVar, runnable, runnable2, (byte) 20));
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
        qxc qxcVar = this.h;
        de0 de0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            rb0 rb0Var = this.c;
            rb0Var.q(user4);
            de0Var.g(this.r, rb0Var);
            textView.setText(jfc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                qxcVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            qxcVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = xrb.K(hl.M(34.0f), -1);
                this.e = K;
                vsb.x(de0Var, K, xrb.Fi, this.a, PorterDuff.Mode.SRC_IN);
            }
            de0Var.setImageDrawable(new jn2(this.e, getContext().getResources().getDrawable(2131231836).mutate()));
            textView.setText(xd6.M0(2131742741, null));
            qxcVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            qxcVar.c(null, true);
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
        qxc qxcVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qxcVar.getLayoutParams();
        int ceil = ((int) Math.ceil(qxcVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
