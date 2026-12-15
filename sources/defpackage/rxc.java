package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class rxc extends FrameLayout {
    public final utc a;
    public qxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public rxc(Activity activity, utc utcVar) {
        super(activity);
        this.a = utcVar;
        setWillNotDraw(true);
        qxc qxcVar = new qxc(activity, utcVar);
        this.b = qxcVar;
        addView(qxcVar, j3f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, j3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, j3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new eb9(2131623946, i, i, true, null);
        this.b.b = new eb9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        qxc qxcVar = new qxc(getContext(), this.a);
        if (i == 2131623963) {
            eb9 eb9Var = new eb9(i, i2, i2, true, null);
            qxcVar.c = eb9Var;
            eb9Var.N(qxcVar);
        } else {
            qxcVar.a = new eb9(i, i2, i2, true, null);
            eb9 eb9Var2 = new eb9(i, i2, i2, true, null);
            qxcVar.b = eb9Var2;
            eb9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        qxcVar.a(i3, z, false);
        qxcVar.setAlpha(0.0f);
        qxcVar.setOnBtnClickedListener(this.b.y);
        addView(qxcVar, j3f.a(53.5f, 53.5f, 1));
        qxc qxcVar2 = this.b;
        this.b = qxcVar;
        qxcVar.animate().alpha(1.0f).setDuration(250L).start();
        qxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new a98((Object) this, (Object) qxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new eb9(2131624203, i, i, true, null);
        this.b.b = new eb9(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(pxc pxcVar) {
        this.b.setOnBtnClickedListener(pxcVar);
    }
}
