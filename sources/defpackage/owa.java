package defpackage;

import android.view.View;
public final class owa implements View.OnClickListener {
    public final byte a;
    public final axa b;

    public owa(axa axaVar, byte b) {
        this.a = b;
        this.b = axaVar;
    }

    @Override
    public final void onClick(View view) {
        ywa ywaVar;
        byte b = this.a;
        axa axaVar = this.b;
        switch (b) {
            case 0:
                if (axaVar.T.getAlpha() >= 1.0f) {
                    axaVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (axaVar.T.getAlpha() >= 1.0f) {
                    axaVar.k0.run();
                    return;
                }
                return;
            case 2:
                axaVar.c((qwa) view);
                return;
            case 3:
                axaVar.c((qwa) view);
                return;
            default:
                ywa ywaVar2 = (ywa) view;
                if (ywaVar2.n) {
                    Runnable runnable = axaVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                fwc fwcVar = ywaVar2.r;
                if (fwcVar == null) {
                    fwcVar = null;
                }
                boolean z = true;
                if (fwcVar != null && !ywaVar2.s) {
                    ywaVar2.a(null, true);
                    axaVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    ywa[] ywaVarArr = axaVar.n;
                    if (i < ywaVarArr.length && (ywaVar = ywaVarArr[i]) != view) {
                        if (ywaVar != null) {
                            fwc fwcVar2 = ywaVar.r;
                            if (fwcVar2 == null) {
                                fwcVar2 = null;
                            }
                            if (fwcVar2 != null) {
                                z = false;
                            }
                        }
                        i++;
                    }
                }
                axaVar.j0.a(new li9(axaVar, ywaVar2, (byte) 17), Boolean.valueOf(z));
                return;
        }
    }
}
