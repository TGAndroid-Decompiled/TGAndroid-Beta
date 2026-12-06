package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class h0a extends na {
    public final SaveToGallerySettingsActivity d;

    public h0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        return ((i0a) this.d.s.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String str;
        View view = ef9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((i0a) arrayList.get(i)).a == 1) {
            ksb ksbVar = (ksb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            ksbVar.setNeedDivider(z);
        } else if (((i0a) arrayList.get(i)).a == 6) {
            osb osbVar = (osb) view;
            l0a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                osbVar.f(fg6.M0(2131745593, null), c0.a, true);
                int i2 = svb.ak;
                osbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.b0(osbVar, i2);
                return;
            }
            osbVar.f(fg6.M0(2131745586, null), c0.b, false);
            int i3 = svb.Xj;
            osbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.b0(osbVar, i3);
        } else if (((i0a) arrayList.get(i)).a == 7) {
            atb atbVar = (atb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    atbVar.setText(fg6.a0("SaveToGalleryVideoHintCurrent", null, 2131745589, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    atbVar.setText(fg6.a0("SaveToGalleryVideoHintUser", null, 2131745587, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    atbVar.setText(fg6.a0("SaveToGalleryVideoHintChannels", null, 2131745590, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    atbVar.setText(fg6.a0("SaveToGalleryVideoHintGroup", null, 2131745588, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            atbVar.setText(((i0a) arrayList.get(i)).d);
        } else if (((i0a) arrayList.get(i)).a == 5) {
            ((vj5) view).setText(((i0a) arrayList.get(i)).d);
        } else if (((i0a) arrayList.get(i)).a == 2) {
            ric ricVar = (ric) view;
            k0a k0aVar = ((i0a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(k0aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = fg6.M0(2131745574, null);
                } else {
                    str = nx2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            ricVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (k0aVar.a()) {
                if (k0aVar.a) {
                    sb.append(fg6.M0(2131745593, null));
                }
                if (k0aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = k0aVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(fg6.a0("SaveToGalleryVideosUpTo", null, 2131745585, ul.j0(j2, true, false)));
                    } else {
                        sb.append(fg6.a0("SaveToGalleryVideos", null, 2131745586, new Object[0]));
                    }
                }
            } else {
                sb.append(fg6.M0(2131745594, null));
            }
            if (i == arrayList.size() - 1 || ((i0a) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ricVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        qic qicVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                ksb ksbVar = new ksb(viewGroup.getContext());
                ksbVar.o(2131232107, fg6.M0(2131747598, null), true);
                ksbVar.g(svb.v6, svb.u6);
                qwb.h(svb.d6, null, ksbVar);
                view = ksbVar;
                break;
            case 2:
                View ricVar = new ric(4, 0, null, viewGroup.getContext(), false, false);
                qwb.h(svb.d6, null, ricVar);
                linearLayout = ricVar;
                view = linearLayout;
                break;
            case 3:
                qicVar = new xja(viewGroup.getContext(), (to9) null);
                view = qicVar;
                break;
            case 4:
                ksb ksbVar2 = new ksb(viewGroup.getContext());
                ksbVar2.k(fg6.M0(2131747590, null), false);
                ksbVar2.g(-1, svb.p7);
                qwb.h(svb.d6, null, ksbVar2);
                qicVar = ksbVar2;
                view = qicVar;
                break;
            case 5:
                View vj5Var = new vj5(viewGroup.getContext());
                qwb.h(svb.d6, null, vj5Var);
                qicVar = vj5Var;
                view = qicVar;
                break;
            case 6:
                View osbVar = new osb(viewGroup.getContext());
                qwb.h(svb.d6, null, osbVar);
                qicVar = osbVar;
                view = qicVar;
                break;
            case 7:
                view = new atb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                x5a x5aVar = new x5a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                j0a j0aVar = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar.setTextSize(ul.M(13.0f));
                j0aVar.setText(ul.j0(524288L, true, false));
                frameLayout.addView(j0aVar, n0f.e(-2, -2, 83));
                j0a j0aVar2 = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar2.setTextSize(ul.M(13.0f));
                frameLayout.addView(j0aVar2, n0f.e(-2, -2, 81));
                j0a j0aVar3 = new j0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                j0aVar3.setTextSize(ul.M(13.0f));
                j0aVar3.setText(ul.j0(4194304000L, true, false));
                frameLayout.addView(j0aVar3, n0f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, n0f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(x5aVar, n0f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                x5aVar.setReportChanges(true);
                x5aVar.setDelegate(new vn2(this, x5aVar, j0aVar, j0aVar2, j0aVar3));
                if (((float) j) > 7.340032E7f) {
                    f = f10.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                x5aVar.setProgress(f);
                x5aVar.y.n(false, x5aVar.getProgress());
                qwb.h(svb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                qic qicVar2 = new qic(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (ai3.D(saveToGallerySettingsActivity.b)) {
                    M0 = qh7.s1(SaveToGallerySettingsActivity.Z(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = qh7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                qicVar2.a(null, M0);
                qwb.h(svb.d6, saveToGallerySettingsActivity.getResourceProvider(), qicVar2);
                qicVar = qicVar2;
                view = qicVar;
                break;
            case 10:
                qicVar = new xja(viewGroup.getContext(), (to9) null);
                view = qicVar;
                break;
        }
        return ez6.h(view, view, -1, -2);
    }
}
