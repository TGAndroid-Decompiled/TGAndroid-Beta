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
public final class gwc extends FrameLayout {
    public final kqb a;
    public final FrameLayout b;
    public final rb0 c;
    public final de0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final fwc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public gwc(kqb kqbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new rb0((kqb) null);
        this.a = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, que.c(-1.0f, -1));
        int i = pqb.a7;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(i, kqbVar);
        int i2 = pqb.i6;
        hf0 Z = pqb.Z(v0, pqb.v(v02, pqb.v0(i2, kqbVar)), gl.M(32.0f), gl.M(32.0f));
        jrb M = nrb.M(i);
        jrb p = nrb.p(i, i2);
        frameLayout.setBackground(Z);
        nrb.j(frameLayout, Z, M, p, kqbVar);
        g1f.b(this, 0.02f, 1.2f);
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(gl.M(18.0f));
        frameLayout.addView(de0Var, que.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, pqb.G6, kqbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, que.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        fwc fwcVar = new fwc(this, context);
        this.h = fwcVar;
        frameLayout.addView(fwcVar, que.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232036);
        nrb.s(imageView, pqb.D6, kqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, que.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new bg(this, kqbVar, runnable, runnable2, (byte) 20));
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
        fwc fwcVar = this.h;
        de0 de0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            rb0 rb0Var = this.c;
            rb0Var.q(user4);
            de0Var.g(this.r, rb0Var);
            textView.setText(cec.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                fwcVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            fwcVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = pqb.K(gl.M(34.0f), -1);
                this.e = K;
                nrb.x(de0Var, K, pqb.Fi, this.a, PorterDuff.Mode.SRC_IN);
            }
            de0Var.setImageDrawable(new in2(this.e, getContext().getResources().getDrawable(2131231836).mutate()));
            textView.setText(sc6.M0(2131742741, null));
            fwcVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            fwcVar.c(null, true);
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
        fwc fwcVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fwcVar.getLayoutParams();
        int ceil = ((int) Math.ceil(fwcVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
