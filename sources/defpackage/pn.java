package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class pn extends so {
    public final byte b;

    public pn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qn qnVar = (qn) obj;
                if (qnVar.e != f) {
                    qnVar.e = f;
                    qnVar.g.invalidate();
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
                ((ii3) obj).setClipProgress(f);
                return;
            case 5:
                ((f31) obj).setInOutOffset(f);
                return;
            case 6:
                zv1.Sd = (int) f;
                return;
            case 7:
                ((yd2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((bc7) obj).d = f;
                return;
            case 9:
                ((p52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((x19) obj).setCrossfadeProgress(f);
                return;
            case 12:
                ic9 ic9Var = (ic9) obj;
                ic9Var.H = f;
                ic9Var.c();
                ic9Var.invalidateSelf();
                return;
            case 13:
                ic9 ic9Var2 = (ic9) obj;
                ic9Var2.I = f;
                ic9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                y8a y8aVar = (y8a) obj;
                if (y8aVar.a != f) {
                    y8aVar.a = f;
                    SecretMediaViewer secretMediaViewer = y8aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (y8aVar.b) {
                        xxa xxaVar = secretMediaViewer.R;
                        xxaVar.setPivotX(xxaVar.getWidth());
                        xxa xxaVar2 = secretMediaViewer.R;
                        xxaVar2.setPivotY(xxaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        mtc mtcVar = secretMediaViewer.P;
                        if (mtcVar.y != f2) {
                            mtcVar.y = f2;
                            mtcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (y8aVar.c) {
                        y8aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                kxb kxbVar = (kxb) obj;
                kxbVar.setAnimationProgress(f);
                kxbVar.invalidate();
                return;
            case 18:
                lxb lxbVar = (lxb) obj;
                lxb.a(lxbVar, f);
                lxbVar.invalidate();
                return;
            case 19:
                kyb kybVar = (kyb) obj;
                kyb.a(kybVar, f);
                kybVar.invalidate();
                return;
            default:
                ((jpc) obj).D0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((ii3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((f31) obj).inOutOffset);
            case 6:
                return Float.valueOf(zv1.Sd);
            case 7:
                return Float.valueOf(((yd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((bc7) obj).d);
            case 9:
                return Float.valueOf(((p52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((x19) obj).T);
            case 12:
                return Float.valueOf(((ic9) obj).H);
            case 13:
                return Float.valueOf(((ic9) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((y8a) obj).a);
            case 17:
                return Float.valueOf(((kxb) obj).s);
            case 18:
                return Float.valueOf(((lxb) obj).h);
            case 19:
                return Float.valueOf(((kyb) obj).f);
            default:
                return Float.valueOf(((jpc) obj).u1);
        }
    }
}
