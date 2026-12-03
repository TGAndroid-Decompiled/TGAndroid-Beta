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
public final class oy9 extends la {
    public final SaveToGallerySettingsActivity d;

    public oy9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        return ((py9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String str;
        View view = od9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((py9) arrayList.get(i)).a == 1) {
            pqb pqbVar = (pqb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            pqbVar.setNeedDivider(z);
        } else if (((py9) arrayList.get(i)).a == 6) {
            tqb tqbVar = (tqb) view;
            sy9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                tqbVar.f(of6.M0(2131745635, null), c0.a, true);
                int i2 = wtb.ck;
                tqbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.b0(tqbVar, i2);
                return;
            }
            tqbVar.f(of6.M0(2131745628, null), c0.b, false);
            int i3 = wtb.Zj;
            tqbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.b0(tqbVar, i3);
        } else if (((py9) arrayList.get(i)).a == 7) {
            frb frbVar = (frb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    frbVar.setText(of6.a0("SaveToGalleryVideoHintCurrent", null, 2131745631, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    frbVar.setText(of6.a0("SaveToGalleryVideoHintUser", null, 2131745629, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    frbVar.setText(of6.a0("SaveToGalleryVideoHintChannels", null, 2131745632, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    frbVar.setText(of6.a0("SaveToGalleryVideoHintGroup", null, 2131745630, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            frbVar.setText(((py9) arrayList.get(i)).d);
        } else if (((py9) arrayList.get(i)).a == 5) {
            ((fj5) view).setText(((py9) arrayList.get(i)).d);
        } else if (((py9) arrayList.get(i)).a == 2) {
            ugc ugcVar = (ugc) view;
            ry9 ry9Var = ((py9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(ry9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = of6.M0(2131745616, null);
                } else {
                    str = ix2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            ugcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (ry9Var.a()) {
                if (ry9Var.a) {
                    sb.append(of6.M0(2131745635, null));
                }
                if (ry9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = ry9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(of6.a0("SaveToGalleryVideosUpTo", null, 2131745627, ol.j0(j2, true, false)));
                    } else {
                        sb.append(of6.a0("SaveToGalleryVideos", null, 2131745628, new Object[0]));
                    }
                }
            } else {
                sb.append(of6.M0(2131745636, null));
            }
            if (i == arrayList.size() - 1 || ((py9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ugcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        int i2;
        TLObject M0;
        int i3;
        tgc tgcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                pqb pqbVar = new pqb(viewGroup.getContext());
                pqbVar.o(2131232107, of6.M0(2131747637, null), true);
                pqbVar.g(wtb.v6, wtb.u6);
                uub.h(wtb.d6, null, pqbVar);
                view = pqbVar;
                break;
            case 2:
                View ugcVar = new ugc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, ugcVar);
                linearLayout = ugcVar;
                view = linearLayout;
                break;
            case 3:
                tgcVar = new eia(viewGroup.getContext(), (cn9) null);
                view = tgcVar;
                break;
            case 4:
                pqb pqbVar2 = new pqb(viewGroup.getContext());
                pqbVar2.k(of6.M0(2131747629, null), false);
                pqbVar2.g(-1, wtb.p7);
                uub.h(wtb.d6, null, pqbVar2);
                tgcVar = pqbVar2;
                view = tgcVar;
                break;
            case 5:
                View fj5Var = new fj5(viewGroup.getContext());
                uub.h(wtb.d6, null, fj5Var);
                tgcVar = fj5Var;
                view = tgcVar;
                break;
            case 6:
                View tqbVar = new tqb(viewGroup.getContext());
                uub.h(wtb.d6, null, tqbVar);
                tgcVar = tqbVar;
                view = tgcVar;
                break;
            case 7:
                view = new frb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                e4a e4aVar = new e4a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                qy9 qy9Var = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var.setTextSize(ol.M(13.0f));
                qy9Var.setText(ol.j0(524288L, true, false));
                frameLayout.addView(qy9Var, sye.e(-2, -2, 83));
                qy9 qy9Var2 = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var2.setTextSize(ol.M(13.0f));
                frameLayout.addView(qy9Var2, sye.e(-2, -2, 81));
                qy9 qy9Var3 = new qy9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qy9Var3.setTextSize(ol.M(13.0f));
                qy9Var3.setText(ol.j0(4194304000L, true, false));
                frameLayout.addView(qy9Var3, sye.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, sye.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(e4aVar, sye.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                e4aVar.setReportChanges(true);
                e4aVar.setDelegate(new rn2(this, e4aVar, qy9Var, qy9Var2, qy9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = z00.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                e4aVar.setProgress(f);
                e4aVar.y.n(false, e4aVar.getProgress());
                uub.h(wtb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                tgc tgcVar2 = new tgc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (uh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = yg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = yg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                tgcVar2.a(null, M0);
                uub.h(wtb.d6, saveToGallerySettingsActivity.getResourceProvider(), tgcVar2);
                tgcVar = tgcVar2;
                view = tgcVar;
                break;
            case 10:
                tgcVar = new eia(viewGroup.getContext(), (cn9) null);
                view = tgcVar;
                break;
        }
        return my6.h(view, view, -1, -2);
    }
}
