package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class fh4 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        Drawable drawable;
        hh4 hh4Var = (hh4) view;
        gh4 gh4Var = (gh4) yrcVar.H;
        int i = hh4.V;
        ArrayList arrayList = hh4Var.d;
        ArrayList arrayList2 = hh4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = gh4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    fi4 fi4Var = (fi4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    fi4Var.a(gh4Var.b.contains(Integer.valueOf(i3)), true);
                    fi4Var.setOnClickListener(new v0(gh4Var, i3, (byte) 7));
                }
                return;
            }
        }
        hh4Var.U = new ArrayList(gh4Var.a);
        hh4Var.b();
        ArrayList arrayList4 = gh4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            fi4 fi4Var2 = new fi4(hh4Var, hh4Var.getContext());
            fi4Var2.setTextSize(13.0f);
            fi4Var2.setTypeface(cn.o());
            fi4Var2.setIncludeFontPadding(false);
            fi4Var2.setGravity(17);
            fi4Var2.setText(interestCategory.title);
            fi4Var2.setPadding(cn.M(8.0f), 0, cn.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                pn pnVar = new pn(cn.M(19.0f), fi4Var2);
                fi4Var2.a = pnVar;
                pnVar.y = Integer.valueOf(hh4Var.b);
                fi4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = fi4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = s24.g(str);
                    if (drawable == null) {
                        drawable = s24.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        fi4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, cn.M(19.0f), cn.M(19.0f));
                fi4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                fi4Var2.setCompoundDrawablePadding(cn.M(5.0f));
            }
            fi4Var2.a(gh4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            slf.a(fi4Var2);
            fi4Var2.setContentDescription(interestCategory.title);
            fi4Var2.setOnClickListener(new wk3(gh4Var, interestCategory, (byte) 11));
            arrayList.add(fi4Var2);
            hh4Var.addView(fi4Var2);
        }
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        gh4 gh4Var = (gh4) yrcVar.H;
        gh4 gh4Var2 = (gh4) yrcVar2.H;
        if (gh4Var.a.equals(gh4Var2.a) && gh4Var.b.equals(gh4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        ki4 ki4Var = new ki4(i, z6cVar, context);
        ki4Var.c.setText(uo6.M0(2131747868, null));
        return ki4Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
