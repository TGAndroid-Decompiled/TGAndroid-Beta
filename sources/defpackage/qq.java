package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
public final class qq implements wq, DialogInterface.OnClickListener {
    public xd a;
    public rq b;
    public CharSequence c;
    public final xq d;

    public qq(xq xqVar) {
        this.d = xqVar;
    }

    @Override
    public final boolean a() {
        xd xdVar = this.a;
        if (xdVar != null) {
            return xdVar.isShowing();
        }
        return false;
    }

    @Override
    public final int b() {
        return 0;
    }

    @Override
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void dismiss() {
        xd xdVar = this.a;
        if (xdVar != null) {
            xdVar.dismiss();
            this.a = null;
        }
    }

    @Override
    public final CharSequence f() {
        return this.c;
    }

    @Override
    public final Drawable h() {
        return null;
    }

    @Override
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        xq xqVar = this.d;
        rd rdVar = new rd(xqVar.getPopupContext(), (byte) 0);
        ad adVar = (ad) rdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            adVar.d = charSequence;
        }
        rq rqVar = this.b;
        int selectedItemPosition = xqVar.getSelectedItemPosition();
        adVar.i = rqVar;
        adVar.j = this;
        adVar.m = selectedItemPosition;
        adVar.l = true;
        xd a0 = rdVar.a0();
        this.a = a0;
        AlertController$RecycleListView alertController$RecycleListView = a0.f.e;
        oq.d(alertController$RecycleListView, i);
        oq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override
    public final int o() {
        return 0;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        xq xqVar = this.d;
        xqVar.setSelection(i);
        if (xqVar.getOnItemClickListener() != null) {
            xqVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        this.b = (rq) listAdapter;
    }
}
