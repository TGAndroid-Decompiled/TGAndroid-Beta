package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class dma extends i9 {
    public final ema c;

    public dma(ema emaVar, Context context, cb3 cb3Var) {
        super(context, cb3Var, false);
        this.c = emaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(or2.f(0.18f, -16777216, -1));
        ema emaVar = this.c;
        mma mmaVar = emaVar.y;
        lma lmaVar = mmaVar.I;
        if (lmaVar != null && lmaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (mmaVar.S.a) {
            i = 2131231930;
        } else {
            i = 2131231929;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744813;
        } else {
            i2 = 2131744814;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, xo6.M0(i2, null), false, mmaVar.s);
        if (!mmaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final dma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dma dmaVar = this.b;
                switch (b) {
                    case 0:
                        mma mmaVar2 = dmaVar.c.y;
                        ama amaVar = mmaVar2.S;
                        if (!amaVar.a) {
                            ama amaVar2 = mmaVar2.Q;
                            if (amaVar2 != null) {
                                amaVar.a = true;
                                amaVar2.a = true;
                            } else {
                                amaVar.a = true;
                            }
                            mmaVar2.g(true);
                            mmaVar2.e();
                            mmaVar2.R.a(mmaVar2);
                        }
                        dma dmaVar2 = mmaVar2.f;
                        if (dmaVar2 != null) {
                            dmaVar2.a();
                            return;
                        }
                        return;
                    default:
                        mma mmaVar3 = dmaVar.c.y;
                        ama amaVar3 = mmaVar3.S;
                        if (amaVar3.a) {
                            ama amaVar4 = mmaVar3.Q;
                            if (amaVar4 != null) {
                                amaVar3.a = false;
                                amaVar4.a = false;
                            } else {
                                amaVar3.a = false;
                            }
                            mmaVar3.g(true);
                            mmaVar3.e();
                            mmaVar3.R.a(mmaVar3);
                        }
                        dma dmaVar3 = mmaVar3.f;
                        if (dmaVar3 != null) {
                            dmaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!mmaVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, xo6.M0(2131744812, null), false, mmaVar.s);
        if (mmaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final dma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dma dmaVar = this.b;
                switch (b) {
                    case 0:
                        mma mmaVar2 = dmaVar.c.y;
                        ama amaVar = mmaVar2.S;
                        if (!amaVar.a) {
                            ama amaVar2 = mmaVar2.Q;
                            if (amaVar2 != null) {
                                amaVar.a = true;
                                amaVar2.a = true;
                            } else {
                                amaVar.a = true;
                            }
                            mmaVar2.g(true);
                            mmaVar2.e();
                            mmaVar2.R.a(mmaVar2);
                        }
                        dma dmaVar2 = mmaVar2.f;
                        if (dmaVar2 != null) {
                            dmaVar2.a();
                            return;
                        }
                        return;
                    default:
                        mma mmaVar3 = dmaVar.c.y;
                        ama amaVar3 = mmaVar3.S;
                        if (amaVar3.a) {
                            ama amaVar4 = mmaVar3.Q;
                            if (amaVar4 != null) {
                                amaVar3.a = false;
                                amaVar4.a = false;
                            } else {
                                amaVar3.a = false;
                            }
                            mmaVar3.g(true);
                            mmaVar3.e();
                            mmaVar3.R.a(mmaVar3);
                        }
                        dma dmaVar3 = mmaVar3.f;
                        if (dmaVar3 != null) {
                            dmaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(l8c.B8, mmaVar.s, emaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, mgf.o(-1, 8));
        if (z) {
            i4 = 2131743949;
        } else {
            i4 = 2131743892;
        }
        String M0 = xo6.M0(i4, null);
        cb3 cb3Var = mmaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        n9c.X(textView, l8c.d5, cb3Var);
        textView.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(cn.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, mgf.o(-1, -2));
    }
}
