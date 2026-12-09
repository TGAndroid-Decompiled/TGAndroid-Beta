package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class c1a extends oa {
    public final SaveToGallerySettingsActivity d;

    public c1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        return ((d1a) this.d.s.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String str;
        View view = ig9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((d1a) arrayList.get(i)).a == 1) {
            gtb gtbVar = (gtb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            gtbVar.setNeedDivider(z);
        } else if (((d1a) arrayList.get(i)).a == 6) {
            ktb ktbVar = (ktb) view;
            g1a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                ktbVar.f(kh6.M0(2131745584, null), c0.a, true);
                int i2 = nwb.ak;
                ktbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232148);
                saveToGallerySettingsActivity.b0(ktbVar, i2);
                return;
            }
            ktbVar.f(kh6.M0(2131745577, null), c0.b, false);
            int i3 = nwb.Xj;
            ktbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232151);
            saveToGallerySettingsActivity.b0(ktbVar, i3);
        } else if (((d1a) arrayList.get(i)).a == 7) {
            wtb wtbVar = (wtb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    wtbVar.setText(kh6.a0("SaveToGalleryVideoHintCurrent", null, 2131745580, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    wtbVar.setText(kh6.a0("SaveToGalleryVideoHintUser", null, 2131745578, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    wtbVar.setText(kh6.a0("SaveToGalleryVideoHintChannels", null, 2131745581, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    wtbVar.setText(kh6.a0("SaveToGalleryVideoHintGroup", null, 2131745579, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            wtbVar.setText(((d1a) arrayList.get(i)).d);
        } else if (((d1a) arrayList.get(i)).a == 5) {
            ((zk5) view).setText(((d1a) arrayList.get(i)).d);
        } else if (((d1a) arrayList.get(i)).a == 2) {
            kjc kjcVar = (kjc) view;
            f1a f1aVar = ((d1a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(f1aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = kh6.M0(2131745565, null);
                } else {
                    str = sx2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            kjcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (f1aVar.a()) {
                if (f1aVar.a) {
                    sb.append(kh6.M0(2131745584, null));
                }
                if (f1aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = f1aVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(kh6.a0("SaveToGalleryVideosUpTo", null, 2131745576, bm.j0(j2, true, false)));
                    } else {
                        sb.append(kh6.a0("SaveToGalleryVideos", null, 2131745577, new Object[0]));
                    }
                }
            } else {
                sb.append(kh6.M0(2131745585, null));
            }
            if (i == arrayList.size() - 1 || ((d1a) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            kjcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        jjc jjcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                gtb gtbVar = new gtb(viewGroup.getContext());
                gtbVar.o(2131232109, kh6.M0(2131747589, null), true);
                gtbVar.g(nwb.v6, nwb.u6);
                lxb.h(nwb.d6, null, gtbVar);
                view = gtbVar;
                break;
            case 2:
                View kjcVar = new kjc(4, 0, null, viewGroup.getContext(), false, false);
                lxb.h(nwb.d6, null, kjcVar);
                linearLayout = kjcVar;
                view = linearLayout;
                break;
            case 3:
                jjcVar = new ska(viewGroup.getContext(), (op9) null);
                view = jjcVar;
                break;
            case 4:
                gtb gtbVar2 = new gtb(viewGroup.getContext());
                gtbVar2.k(kh6.M0(2131747581, null), false);
                gtbVar2.g(-1, nwb.p7);
                lxb.h(nwb.d6, null, gtbVar2);
                jjcVar = gtbVar2;
                view = jjcVar;
                break;
            case 5:
                View zk5Var = new zk5(viewGroup.getContext());
                lxb.h(nwb.d6, null, zk5Var);
                jjcVar = zk5Var;
                view = jjcVar;
                break;
            case 6:
                View ktbVar = new ktb(viewGroup.getContext());
                lxb.h(nwb.d6, null, ktbVar);
                jjcVar = ktbVar;
                view = jjcVar;
                break;
            case 7:
                view = new wtb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                r6a r6aVar = new r6a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                e1a e1aVar = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar.setTextSize(bm.M(13.0f));
                e1aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(e1aVar, k1f.e(-2, -2, 83));
                e1a e1aVar2 = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(e1aVar2, k1f.e(-2, -2, 81));
                e1a e1aVar3 = new e1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e1aVar3.setTextSize(bm.M(13.0f));
                e1aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(e1aVar3, k1f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, k1f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(r6aVar, k1f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                r6aVar.setReportChanges(true);
                r6aVar.setDelegate(new ao2(this, r6aVar, e1aVar, e1aVar2, e1aVar3));
                if (((float) j) > 7.340032E7f) {
                    f = k10.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                r6aVar.setProgress(f);
                r6aVar.y.n(false, r6aVar.getProgress());
                lxb.h(nwb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                jjc jjcVar2 = new jjc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (gi3.D(saveToGallerySettingsActivity.b)) {
                    M0 = xi7.s1(SaveToGallerySettingsActivity.Z(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = xi7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                jjcVar2.a(null, M0);
                lxb.h(nwb.d6, saveToGallerySettingsActivity.getResourceProvider(), jjcVar2);
                jjcVar = jjcVar2;
                view = jjcVar;
                break;
            case 10:
                jjcVar = new ska(viewGroup.getContext(), (op9) null);
                view = jjcVar;
                break;
        }
        return j07.h(view, view, -1, -2);
    }
}
