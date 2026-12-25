package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class haa extends oa {
    public final SaveToGallerySettingsActivity d;

    public haa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 1 || i == 2 || i == 4 || i == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.s.size();
    }

    @Override
    public final int d(int i) {
        return ((iaa) this.d.s.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String str;
        View view = vo9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((iaa) arrayList.get(i)).a == 1) {
            w3c w3cVar = (w3c) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            w3cVar.setNeedDivider(z);
        } else if (((iaa) arrayList.get(i)).a == 6) {
            a4c a4cVar = (a4c) view;
            laa j0 = saveToGallerySettingsActivity.j0();
            if (i == saveToGallerySettingsActivity.e) {
                a4cVar.f(uo6.M0(2131745482, null), j0.a, true);
                int i2 = d7c.Uj;
                a4cVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232153);
                saveToGallerySettingsActivity.i0(a4cVar, i2);
                return;
            }
            a4cVar.f(uo6.M0(2131745475, null), j0.b, false);
            int i3 = d7c.Rj;
            a4cVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232156);
            saveToGallerySettingsActivity.i0(a4cVar, i3);
        } else if (((iaa) arrayList.get(i)).a == 7) {
            m4c m4cVar = (m4c) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.j0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    m4cVar.setText(uo6.a0("SaveToGalleryVideoHintCurrent", null, 2131745478, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    m4cVar.setText(uo6.a0("SaveToGalleryVideoHintUser", null, 2131745476, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    m4cVar.setText(uo6.a0("SaveToGalleryVideoHintChannels", null, 2131745479, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    m4cVar.setText(uo6.a0("SaveToGalleryVideoHintGroup", null, 2131745477, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            m4cVar.setText(((iaa) arrayList.get(i)).d);
        } else if (((iaa) arrayList.get(i)).a == 5) {
            ((tr5) view).setText(((iaa) arrayList.get(i)).d);
        } else if (((iaa) arrayList.get(i)).a == 2) {
            vuc vucVar = (vuc) view;
            kaa kaaVar = ((iaa) arrayList.get(i)).c;
            TLObject f2 = saveToGallerySettingsActivity.getMessagesController().f2(kaaVar.d);
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                if (user.self) {
                    str = uo6.M0(2131745463, null);
                } else {
                    str = h03.m(0, user.first_name, user.last_name);
                }
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            } else {
                str = null;
            }
            vucVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (kaaVar.a()) {
                if (kaaVar.a) {
                    sb.append(uo6.M0(2131745482, null));
                }
                if (kaaVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = kaaVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(uo6.a0("SaveToGalleryVideosUpTo", null, 2131745474, cn.j0(j2, true, false)));
                    } else {
                        sb.append(uo6.a0("SaveToGalleryVideos", null, 2131745475, new Object[0]));
                    }
                }
            } else {
                sb.append(uo6.M0(2131745483, null));
            }
            if (i == arrayList.size() - 1 || ((iaa) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vucVar.d(f2, str, sb, z);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        float f;
        int i2;
        TLObject O0;
        int i3;
        uuc uucVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                w3c w3cVar = new w3c(viewGroup.getContext());
                w3cVar.o(2131232114, uo6.M0(2131747488, null), true);
                w3cVar.g(d7c.p6, d7c.o6);
                f8c.h(d7c.X5, null, w3cVar);
                view = w3cVar;
                break;
            case 2:
                View vucVar = new vuc(4, 0, null, viewGroup.getContext(), false, false);
                f8c.h(d7c.X5, null, vucVar);
                view = vucVar;
                break;
            case 3:
                uucVar = new qua(viewGroup.getContext(), (hd9) null);
                view = uucVar;
                break;
            case 4:
                w3c w3cVar2 = new w3c(viewGroup.getContext());
                w3cVar2.k(uo6.M0(2131747480, null), false);
                w3cVar2.g(-1, d7c.j7);
                f8c.h(d7c.X5, null, w3cVar2);
                uucVar = w3cVar2;
                view = uucVar;
                break;
            case 5:
                View tr5Var = new tr5(viewGroup.getContext());
                f8c.h(d7c.X5, null, tr5Var);
                uucVar = tr5Var;
                view = uucVar;
                break;
            case 6:
                View a4cVar = new a4c(viewGroup.getContext());
                f8c.h(d7c.X5, null, a4cVar);
                uucVar = a4cVar;
                view = uucVar;
                break;
            case 7:
                view = new m4c(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                dga dgaVar = new dga(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                jaa jaaVar = new jaa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jaaVar.setTextSize(cn.M(13.0f));
                jaaVar.setText(cn.j0(524288L, true, false));
                frameLayout.addView(jaaVar, eff.e(-2, -2, 83));
                jaa jaaVar2 = new jaa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jaaVar2.setTextSize(cn.M(13.0f));
                frameLayout.addView(jaaVar2, eff.e(-2, -2, 81));
                jaa jaaVar3 = new jaa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jaaVar3.setTextSize(cn.M(13.0f));
                long j = 4194304000L;
                jaaVar3.setText(cn.j0(4194304000L, true, false));
                frameLayout.addView(jaaVar3, eff.e(-2, -2, 85));
                linearLayout.addView(frameLayout, eff.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(dgaVar, eff.t(-1, 38, 0, 5, 0, 5, 4));
                long j2 = saveToGallerySettingsActivity.j0().c;
                if (j2 >= 0 && j2 <= 4194304000L) {
                    j = j2;
                }
                dgaVar.setReportChanges(true);
                dgaVar.setDelegate(new pq2((byte) 14, this, dgaVar, jaaVar, jaaVar2, jaaVar3, false));
                if (((float) j) > 7.340032E7f) {
                    f = y50.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                dgaVar.setProgress(f);
                dgaVar.y.n(false, dgaVar.getProgress());
                f8c.h(d7c.X5, null, linearLayout);
                view = linearLayout;
                break;
            case 9:
                uuc uucVar2 = new uuc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (im3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = cq7.w1(i3).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = cq7.w1(i2).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                uucVar2.a(null, O0);
                f8c.h(d7c.X5, saveToGallerySettingsActivity.getResourceProvider(), uucVar2);
                uucVar = uucVar2;
                view = uucVar;
                break;
            case 10:
                uucVar = new qua(viewGroup.getContext(), (hd9) null);
                view = uucVar;
                break;
        }
        return jz6.h(view, view, -1, -2);
    }
}
