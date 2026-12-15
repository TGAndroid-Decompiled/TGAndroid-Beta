package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class pca extends i9 {
    public final qca c;

    public pca(qca qcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = qcaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        qca qcaVar = this.c;
        yca ycaVar = qcaVar.y;
        xca xcaVar = ycaVar.F;
        if (xcaVar != null && xcaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (ycaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744923;
        } else {
            i2 = 2131744924;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ii6.M0(i2, null), false, ycaVar.s);
        if (!ycaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final pca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pca pcaVar = this.b;
                switch (b) {
                    case 0:
                        yca ycaVar2 = pcaVar.c.y;
                        mca mcaVar = ycaVar2.P;
                        if (!mcaVar.a) {
                            mca mcaVar2 = ycaVar2.N;
                            if (mcaVar2 != null) {
                                mcaVar.a = true;
                                mcaVar2.a = true;
                            } else {
                                mcaVar.a = true;
                            }
                            ycaVar2.g(true);
                            ycaVar2.e();
                            ycaVar2.O.a(ycaVar2);
                        }
                        pca pcaVar2 = ycaVar2.f;
                        if (pcaVar2 != null) {
                            pcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        yca ycaVar3 = pcaVar.c.y;
                        mca mcaVar3 = ycaVar3.P;
                        if (mcaVar3.a) {
                            mca mcaVar4 = ycaVar3.N;
                            if (mcaVar4 != null) {
                                mcaVar3.a = false;
                                mcaVar4.a = false;
                            } else {
                                mcaVar3.a = false;
                            }
                            ycaVar3.g(true);
                            ycaVar3.e();
                            ycaVar3.O.a(ycaVar3);
                        }
                        pca pcaVar3 = ycaVar3.f;
                        if (pcaVar3 != null) {
                            pcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!ycaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ii6.M0(2131744922, null), false, ycaVar.s);
        if (ycaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final pca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pca pcaVar = this.b;
                switch (b) {
                    case 0:
                        yca ycaVar2 = pcaVar.c.y;
                        mca mcaVar = ycaVar2.P;
                        if (!mcaVar.a) {
                            mca mcaVar2 = ycaVar2.N;
                            if (mcaVar2 != null) {
                                mcaVar.a = true;
                                mcaVar2.a = true;
                            } else {
                                mcaVar.a = true;
                            }
                            ycaVar2.g(true);
                            ycaVar2.e();
                            ycaVar2.O.a(ycaVar2);
                        }
                        pca pcaVar2 = ycaVar2.f;
                        if (pcaVar2 != null) {
                            pcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        yca ycaVar3 = pcaVar.c.y;
                        mca mcaVar3 = ycaVar3.P;
                        if (mcaVar3.a) {
                            mca mcaVar4 = ycaVar3.N;
                            if (mcaVar4 != null) {
                                mcaVar3.a = false;
                                mcaVar4.a = false;
                            } else {
                                mcaVar3.a = false;
                            }
                            ycaVar3.g(true);
                            ycaVar3.e();
                            ycaVar3.O.a(ycaVar3);
                        }
                        pca pcaVar3 = ycaVar3.f;
                        if (pcaVar3 != null) {
                            pcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(eyb.B8, ycaVar.s, qcaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, j3f.o(-1, 8));
        if (z) {
            i4 = 2131744059;
        } else {
            i4 = 2131744002;
        }
        String M0 = ii6.M0(i4, null);
        s83 s83Var = ycaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        gzb.X(textView, eyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, j3f.o(-1, -2));
    }
}
