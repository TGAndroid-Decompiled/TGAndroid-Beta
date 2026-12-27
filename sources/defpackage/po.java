package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class po extends rp {
    public final byte b;

    public po(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qo qoVar = (qo) obj;
                if (qoVar.e != f) {
                    qoVar.e = f;
                    qoVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((vl3) obj).setClipProgress(f);
                return;
            case 5:
                ((u41) obj).setInOutOffset(f);
                return;
            case 6:
                rx1.Yd = (int) f;
                return;
            case 7:
                ((wf2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((rh7) obj).d = f;
                return;
            case 9:
                ((n72) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((m89) obj).setCrossfadeProgress(f);
                return;
            case 12:
                xi9 xi9Var = (xi9) obj;
                xi9Var.K = f;
                xi9Var.c();
                xi9Var.invalidateSelf();
                return;
            case 13:
                xi9 xi9Var2 = (xi9) obj;
                xi9Var2.L = f;
                xi9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                bga bgaVar = (bga) obj;
                if (bgaVar.a != f) {
                    bgaVar.a = f;
                    SecretMediaViewer secretMediaViewer = bgaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (bgaVar.b) {
                        i5b i5bVar = secretMediaViewer.U;
                        i5bVar.setPivotX(i5bVar.getWidth());
                        i5b i5bVar2 = secretMediaViewer.U;
                        i5bVar2.setPivotY(i5bVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        ame ameVar = secretMediaViewer.S;
                        if (ameVar.y != f2) {
                            ameVar.y = f2;
                            ameVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (bgaVar.c) {
                        bgaVar.setTranslationY((1.0f - f) * an.O(24.0f));
                    }
                    secretMediaViewer.T.setAlpha(f);
                    return;
                }
                return;
            case 17:
                lod lodVar = (lod) obj;
                lodVar.setAnimationProgress(f);
                lodVar.invalidate();
                return;
            case 18:
                mod modVar = (mod) obj;
                mod.a(modVar, f);
                modVar.invalidate();
                return;
            case 19:
                kpd kpdVar = (kpd) obj;
                kpd.a(kpdVar, f);
                kpdVar.invalidate();
                return;
            default:
                ((xge) obj).D0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qo) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((vl3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((u41) obj).inOutOffset);
            case 6:
                return Float.valueOf(rx1.Yd);
            case 7:
                return Float.valueOf(((wf2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((rh7) obj).d);
            case 9:
                return Float.valueOf(((n72) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((m89) obj).W);
            case 12:
                return Float.valueOf(((xi9) obj).K);
            case 13:
                return Float.valueOf(((xi9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((bga) obj).a);
            case 17:
                return Float.valueOf(((lod) obj).s);
            case 18:
                return Float.valueOf(((mod) obj).h);
            case 19:
                return Float.valueOf(((kpd) obj).f);
            default:
                return Float.valueOf(((xge) obj).x1);
        }
    }
}
