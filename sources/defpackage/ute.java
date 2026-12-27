package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ute extends FrameLayout {
    public final upe a;
    public tte b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ute(Activity activity, upe upeVar) {
        super(activity);
        this.a = upeVar;
        setWillNotDraw(true);
        tte tteVar = new tte(activity, upeVar);
        this.b = tteVar;
        addView(tteVar, tzg.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, tzg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tzg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new qj9(2131623946, i, i, true, null);
        this.b.b = new qj9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        tte tteVar = new tte(getContext(), this.a);
        if (i == 2131623963) {
            qj9 qj9Var = new qj9(i, i2, i2, true, null);
            tteVar.c = qj9Var;
            qj9Var.N(tteVar);
        } else {
            tteVar.a = new qj9(i, i2, i2, true, null);
            qj9 qj9Var2 = new qj9(i, i2, i2, true, null);
            tteVar.b = qj9Var2;
            qj9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        tteVar.a(i3, z, false);
        tteVar.setAlpha(0.0f);
        tteVar.setOnBtnClickedListener(this.b.y);
        addView(tteVar, tzg.a(53.5f, 53.5f, 1));
        tte tteVar2 = this.b;
        this.b = tteVar;
        tteVar.animate().alpha(1.0f).setDuration(250L).start();
        tteVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ah8((Object) this, (Object) tteVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new qj9(2131624217, i, i, true, null);
        this.b.b = new qj9(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r18, boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ute.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(ste steVar) {
        this.b.setOnBtnClickedListener(steVar);
    }
}
