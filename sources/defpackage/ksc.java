package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ksc extends FrameLayout {
    public final noc a;
    public jsc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ksc(Activity activity, noc nocVar) {
        super(activity);
        this.a = nocVar;
        setWillNotDraw(true);
        jsc jscVar = new jsc(activity, nocVar);
        this.b = jscVar;
        addView(jscVar, uxe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, uxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, uxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new r69(2131623946, i, i, true, null);
        this.b.b = new r69(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        jsc jscVar = new jsc(getContext(), this.a);
        if (i == 2131623963) {
            r69 r69Var = new r69(i, i2, i2, true, null);
            jscVar.c = r69Var;
            r69Var.M(jscVar);
        } else {
            jscVar.a = new r69(i, i2, i2, true, null);
            r69 r69Var2 = new r69(i, i2, i2, true, null);
            jscVar.b = r69Var2;
            r69Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        jscVar.a(i3, z, false);
        jscVar.setAlpha(0.0f);
        jscVar.setOnBtnClickedListener(this.b.y);
        addView(jscVar, uxe.a(53.5f, 53.5f, 1));
        jsc jscVar2 = this.b;
        this.b = jscVar;
        jscVar.animate().alpha(1.0f).setDuration(250L).start();
        jscVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ji8((Object) this, (Object) jscVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new r69(2131624202, i, i, true, null);
        this.b.b = new r69(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(isc iscVar) {
        this.b.setOnBtnClickedListener(iscVar);
    }
}
