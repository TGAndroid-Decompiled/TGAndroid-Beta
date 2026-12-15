package defpackage;

import android.content.Context;
import android.view.View;
public final class eda extends k38 {
    public final smb c;
    public final Context d;
    public final hda e;

    public eda(hda hdaVar, smb smbVar, Context context) {
        this.e = hdaVar;
        this.c = smbVar;
        this.d = context;
    }

    @Override
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(rsc rscVar, int i) {
        hda hdaVar = this.e;
        dda ddaVar = new dda(this, this.c, this.d, hdaVar.I, new kp9(this, (byte) 6));
        ddaVar.setTag(Integer.valueOf(i));
        ddaVar.setShadowDrawable(hdaVar.s);
        ddaVar.setPadding(0, bm.M(16.0f), 0, 0);
        ddaVar.f(hdaVar.E, (gda) hdaVar.G.get(i));
        ddaVar.setListBottomPadding(hdaVar.d);
        rscVar.addView(ddaVar);
        hdaVar.H.add(ddaVar);
        return ddaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
