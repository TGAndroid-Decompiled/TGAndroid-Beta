package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bof extends FrameLayout {
    public final gkf a;
    public aof b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public bof(Activity activity, gkf gkfVar) {
        super(activity);
        this.a = gkfVar;
        setWillNotDraw(true);
        aof aofVar = new aof(activity, gkfVar);
        this.b = aofVar;
        addView(aofVar, euh.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, euh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, euh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new ic9(2131623946, i, i, true, null);
        this.b.b = new ic9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        aof aofVar = new aof(getContext(), this.a);
        if (i == 2131623963) {
            ic9 ic9Var = new ic9(i, i2, i2, true, null);
            aofVar.c = ic9Var;
            ic9Var.N(aofVar);
        } else {
            aofVar.a = new ic9(i, i2, i2, true, null);
            ic9 ic9Var2 = new ic9(i, i2, i2, true, null);
            aofVar.b = ic9Var2;
            ic9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        aofVar.a(i3, z, false);
        aofVar.setAlpha(0.0f);
        aofVar.setOnBtnClickedListener(this.b.y);
        addView(aofVar, euh.a(53.5f, 53.5f, 1));
        aof aofVar2 = this.b;
        this.b = aofVar;
        aofVar.animate().alpha(1.0f).setDuration(250L).start();
        aofVar2.animate().alpha(0.0f).setDuration(250L).setListener(new wa8((Object) this, (Object) aofVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new ic9(2131624217, i, i, true, null);
        this.b.b = new ic9(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bof.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(znf znfVar) {
        this.b.setOnBtnClickedListener(znfVar);
    }
}
