package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class cq9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final iq9 b;

    public cq9(iq9 iq9Var, byte b) {
        this.a = b;
        this.b = iq9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        iq9 iq9Var = this.b;
        switch (b) {
            case 0:
                if (iq9Var.A == cameraCaptureSession) {
                    iq9Var.A = null;
                    iq9Var.C = null;
                    iq9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (iq9Var.z == cameraCaptureSession) {
                    iq9Var.z = null;
                    iq9Var.B = null;
                    iq9Var.P = false;
                    iq9Var.j.b("capture session closed");
                    return;
                }
                return;
        }
    }

    @Override
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                iq9 iq9Var = this.b;
                if (iq9Var.k0 && iq9Var.o0 != null && cameraCaptureSession.getDevice() == iq9Var.o0) {
                    iq9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                iq9 iq9Var2 = this.b;
                if (iq9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    iq9 iq9Var3 = this.b;
                    if (device != iq9Var3.y) {
                        iq9Var2 = iq9Var3;
                    } else {
                        if (iq9Var3.z == cameraCaptureSession) {
                            iq9Var3.z = null;
                            iq9Var3.B = null;
                        }
                        if (iq9Var3.U) {
                            iq9 iq9Var4 = this.b;
                            if (iq9Var4.y != null && !iq9Var4.Y) {
                                iq9 iq9Var5 = this.b;
                                if (iq9Var5.k0) {
                                    iq9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (iq9Var5.I == wr9.FPS_60) {
                                    iq9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    iq9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                mq9 mq9Var = iq9Var2.j;
                mq9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        fq9 fq9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    iq9 iq9Var = this.b;
                    if (iq9Var.k0 && iq9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        iq9 iq9Var2 = this.b;
                        CameraDevice cameraDevice = iq9Var2.o0;
                        if (device == cameraDevice && (surface = iq9Var2.u) != null && (fq9Var = iq9Var2.p0) != null) {
                            try {
                                iq9Var2.A = cameraCaptureSession;
                                iq9Var2.C = iq9Var2.u(cameraDevice, surface, fq9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                iq9 iq9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, iq9Var3.r1, iq9Var3.n);
                                iq9 iq9Var4 = this.b;
                                iq9Var4.m0 = true;
                                iq9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + iq9.x(this.b.E0));
                                this.b.n();
                                return;
                            } catch (Exception e) {
                                this.b.y("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    iq9 iq9Var5 = this.b;
                    CameraDevice cameraDevice2 = iq9Var5.y;
                    if (device2 == cameraDevice2) {
                        iq9Var5.z = cameraCaptureSession;
                        try {
                            iq9Var5.F = iq9Var5.G;
                            if (cameraDevice2 != null && iq9Var5.t != null) {
                                iq9Var5.B = iq9Var5.u(cameraDevice2, iq9Var5.t, iq9Var5.g(), true, true);
                                rq9 rq9Var = this.b.v;
                                if (rq9Var != null) {
                                    Handler handler = rq9Var.u;
                                    if (rq9Var.r0 && handler != null) {
                                        handler.post(new oq9(rq9Var, (byte) 0));
                                    }
                                }
                                iq9 iq9Var6 = this.b;
                                if (iq9Var6.k0 && iq9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (iq9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = iq9Var6.z;
                                CaptureRequest.Builder builder = iq9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), iq9Var6.r1, iq9Var6.n);
                                }
                                iq9 iq9Var7 = this.b;
                                if (iq9Var7.k0) {
                                    iq9Var7.l0 = true;
                                }
                                if (!z) {
                                    iq9Var7.W = false;
                                }
                                if (z2) {
                                    iq9Var7.V = false;
                                }
                                iq9Var7.X = z2;
                                mq9 mq9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(iq9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(iq9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + iq9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                mq9Var.b(sb.toString());
                                iq9 iq9Var8 = this.b;
                                iq9Var8.c.post(new xp9(iq9Var8, (byte) 4));
                                iq9 iq9Var9 = this.b;
                                et8 et8Var = iq9Var9.k;
                                ur9 ur9Var = iq9Var9.F;
                                vr9 vr9Var = iq9Var9.H;
                                wr9 wr9Var = iq9Var9.I;
                                Size size = iq9Var9.q;
                                iq9 iq9Var10 = this.b;
                                ((bs9) et8Var.b).i.post(new tt6(et8Var, new eq9(ur9Var, vr9Var, wr9Var, size, iq9Var10.N, iq9Var10.E()), z2, (byte) 20));
                                iq9 iq9Var11 = this.b;
                                if (z) {
                                    iq9Var11.n();
                                    return;
                                }
                                ur9 ur9Var2 = iq9Var11.E;
                                iq9 iq9Var12 = this.b;
                                if (ur9Var2 != iq9Var12.F) {
                                    iq9Var12.Y(iq9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            iq9 iq9Var13 = this.b;
                            if (iq9Var13.k0) {
                                iq9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (iq9Var13.I == wr9.FPS_60) {
                                iq9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                iq9Var13.M(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
