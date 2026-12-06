package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class in extends ko {
    public final byte b;

    public in(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                jn jnVar = (jn) obj;
                if (jnVar.e != f) {
                    jnVar.e = f;
                    jnVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((sh3) obj).setClipProgress(f);
                return;
            case 5:
                ((d31) obj).setInOutOffset(f);
                return;
            case 6:
                gw1.Md = (int) f;
                return;
            case 7:
                ((qd2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((g97) obj).d = f;
                return;
            case 9:
                ((v52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((fy8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                k89 k89Var = (k89) obj;
                k89Var.H = f;
                k89Var.c();
                k89Var.invalidateSelf();
                return;
            case 13:
                k89 k89Var2 = (k89) obj;
                k89Var2.I = f;
                k89Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                h5a h5aVar = (h5a) obj;
                if (h5aVar.a != f) {
                    h5aVar.a = f;
                    SecretMediaViewer secretMediaViewer = h5aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (h5aVar.b) {
                        tta ttaVar = secretMediaViewer.R;
                        ttaVar.setPivotX(ttaVar.getWidth());
                        tta ttaVar2 = secretMediaViewer.R;
                        ttaVar2.setPivotY(ttaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        qnc qncVar = secretMediaViewer.P;
                        if (qncVar.y != f2) {
                            qncVar.y = f2;
                            qncVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (h5aVar.c) {
                        h5aVar.setTranslationY((1.0f - f) * ul.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                osb osbVar = (osb) obj;
                osbVar.setAnimationProgress(f);
                osbVar.invalidate();
                return;
            case 18:
                psb psbVar = (psb) obj;
                psb.a(psbVar, f);
                psbVar.invalidate();
                return;
            case 19:
                ntb ntbVar = (ntb) obj;
                ntb.a(ntbVar, f);
                ntbVar.invalidate();
                return;
            default:
                ((ujc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((jn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((sh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((d31) obj).inOutOffset);
            case 6:
                return Float.valueOf(gw1.Md);
            case 7:
                return Float.valueOf(((qd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((g97) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((fy8) obj).T);
            case 12:
                return Float.valueOf(((k89) obj).H);
            case 13:
                return Float.valueOf(((k89) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((h5a) obj).a);
            case 17:
                return Float.valueOf(((osb) obj).s);
            case 18:
                return Float.valueOf(((psb) obj).h);
            case 19:
                return Float.valueOf(((ntb) obj).f);
            default:
                return Float.valueOf(((ujc) obj).u1);
        }
    }
}
