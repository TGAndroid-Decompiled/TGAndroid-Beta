package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
public final class mr implements sr, DialogInterface.OnClickListener {
    public cf a;
    public nr b;
    public CharSequence c;
    public final tr d;

    public mr(tr trVar) {
        this.d = trVar;
    }

    @Override
    public final boolean a() {
        cf cfVar = this.a;
        if (cfVar != null) {
            return cfVar.isShowing();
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
    public final CharSequence d() {
        return this.c;
    }

    @Override
    public final void dismiss() {
        cf cfVar = this.a;
        if (cfVar != null) {
            cfVar.dismiss();
            this.a = null;
        }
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
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void n(int i, int i2) {
        if (this.b == null) {
            return;
        }
        tr trVar = this.d;
        pe peVar = new pe(trVar.getPopupContext());
        ae aeVar = (ae) peVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            aeVar.f = charSequence;
        }
        nr nrVar = this.b;
        int selectedItemPosition = trVar.getSelectedItemPosition();
        aeVar.l = nrVar;
        aeVar.m = this;
        aeVar.a = selectedItemPosition;
        aeVar.b = true;
        cf s = peVar.s();
        this.a = s;
        AlertController$RecycleListView alertController$RecycleListView = s.f.e;
        kr.d(alertController$RecycleListView, i);
        kr.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override
    public final int o() {
        return 0;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        tr trVar = this.d;
        trVar.setSelection(i);
        if (trVar.getOnItemClickListener() != null) {
            trVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override
    public final void p(ListAdapter listAdapter) {
        this.b = (nr) listAdapter;
    }
}
