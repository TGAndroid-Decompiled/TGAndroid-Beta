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
public final class syc extends FrameLayout {
    public final vsb a;
    public final FrameLayout b;
    public final bc0 c;
    public final ne0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final ryc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public syc(vsb vsbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new bc0((vsb) null);
        this.a = vsbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, rxe.c(-1.0f, -1));
        int i = zsb.a7;
        int v0 = zsb.v0(i, vsbVar);
        int v02 = zsb.v0(i, vsbVar);
        int i2 = zsb.i6;
        rf0 Z = zsb.Z(v0, zsb.v(v02, zsb.v0(i2, vsbVar)), gl.M(32.0f), gl.M(32.0f));
        ttb M = xtb.M(i);
        ttb p = xtb.p(i, i2);
        frameLayout.setBackground(Z);
        xtb.j(frameLayout, Z, M, p, vsbVar);
        c4f.b(this, 0.02f, 1.2f);
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        frameLayout.addView(ne0Var, rxe.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        xtb.X(textView, zsb.G6, vsbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, rxe.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        ryc rycVar = new ryc(this, context);
        this.h = rycVar;
        frameLayout.addView(rycVar, rxe.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232036);
        xtb.s(imageView, zsb.D6, vsbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, rxe.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new bg(this, vsbVar, runnable, runnable2, (byte) 20));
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
        ryc rycVar = this.h;
        ne0 ne0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            bc0 bc0Var = this.c;
            bc0Var.q(user4);
            ne0Var.g(this.r, bc0Var);
            textView.setText(lgc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                rycVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            rycVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = zsb.K(gl.M(34.0f), -1);
                this.e = K;
                xtb.x(ne0Var, K, zsb.Fi, this.a, PorterDuff.Mode.SRC_IN);
            }
            ne0Var.setImageDrawable(new co2(this.e, getContext().getResources().getDrawable(2131231836).mutate()));
            textView.setText(ue6.M0(2131742741, null));
            rycVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            rycVar.c(null, true);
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
        ryc rycVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rycVar.getLayoutParams();
        int ceil = ((int) Math.ceil(rycVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
