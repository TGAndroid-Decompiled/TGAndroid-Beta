package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class jv9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final ov9 b;

    public jv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                if (ov9Var.A == cameraCaptureSession) {
                    ov9Var.A = null;
                    ov9Var.C = null;
                    ov9Var.q0 = false;
                    return;
                }
                return;
            default:
                if (ov9Var.z == cameraCaptureSession) {
                    ov9Var.z = null;
                    ov9Var.B = null;
                    ov9Var.Q = false;
                    ov9Var.j.b("capture session closed");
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
                if (this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    ov9 ov9Var = this.b;
                    if (device == ov9Var.s0) {
                        ov9Var.z("standby session configuration failed", null, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                ov9 ov9Var2 = this.b;
                if (ov9Var2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    ov9 ov9Var3 = this.b;
                    if (device2 != ov9Var3.y) {
                        ov9Var2 = ov9Var3;
                    } else {
                        if (ov9Var3.z == cameraCaptureSession) {
                            ov9Var3.z = null;
                            ov9Var3.B = null;
                        }
                        if (ov9Var3.V) {
                            ov9 ov9Var4 = this.b;
                            if (ov9Var4.y != null && !ov9Var4.Z) {
                                boolean z = this.b.n0;
                                ov9 ov9Var5 = this.b;
                                if (z) {
                                    ov9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (ov9Var5.I == kx9.FPS_60) {
                                    ov9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    ov9Var5.R(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                rv9 rv9Var = ov9Var2.j;
                rv9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        mv9 mv9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    ov9 ov9Var = this.b;
                    CameraDevice cameraDevice = ov9Var.s0;
                    if (device == cameraDevice && (surface = ov9Var.u) != null && (mv9Var = ov9Var.t0) != null) {
                        try {
                            ov9Var.A = cameraCaptureSession;
                            ov9Var.C = ov9Var.v(cameraDevice, surface, mv9Var, false, true);
                            CaptureRequest build = this.b.C.build();
                            ov9 ov9Var2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, ov9Var2.B1, ov9Var2.n);
                            ov9 ov9Var3 = this.b;
                            ov9Var3.q0 = true;
                            ov9Var3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + ov9.y(this.b.I0));
                            this.b.o();
                            return;
                        } catch (Exception e) {
                            this.b.z("standby request submission failed", e, true);
                            return;
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    ov9 ov9Var4 = this.b;
                    CameraDevice cameraDevice2 = ov9Var4.y;
                    if (device2 == cameraDevice2) {
                        ov9Var4.z = cameraCaptureSession;
                        try {
                            ov9Var4.F = ov9Var4.G;
                            if (cameraDevice2 != null && ov9Var4.t != null) {
                                ov9Var4.B = ov9Var4.v(cameraDevice2, ov9Var4.t, ov9Var4.g(), true, true);
                                ew9 ew9Var = this.b.v;
                                if (ew9Var != null) {
                                    Handler handler = ew9Var.E;
                                    if (ew9Var.W0 && handler != null) {
                                        handler.post(new aw9(ew9Var, (byte) 5));
                                    }
                                }
                                if (this.b.n0 && this.b.u0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ov9 ov9Var5 = this.b;
                                if (ov9Var5.X && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = ov9Var5.z;
                                CaptureRequest.Builder builder = ov9Var5.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), ov9Var5.B1, ov9Var5.n);
                                }
                                boolean z3 = this.b.e0;
                                ov9 ov9Var6 = this.b;
                                if (!z3) {
                                    ov9Var6.n.removeCallbacks(ov9Var6.p1);
                                    ov9 ov9Var7 = this.b;
                                    ov9Var7.n.postDelayed(ov9Var7.p1, 2000L);
                                } else {
                                    ov9Var6.Z();
                                }
                                if (this.b.n0) {
                                    this.b.p0 = true;
                                }
                                if (!z) {
                                    this.b.X = false;
                                }
                                if (z2) {
                                    this.b.W = false;
                                }
                                this.b.Y = z2;
                                rv9 rv9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(ov9.y(this.b.I0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(ov9.y(this.b.G0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + ov9.y(this.b.J0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                rv9Var.b(sb.toString());
                                ov9 ov9Var8 = this.b;
                                ov9Var8.c.post(new cv9(ov9Var8, (byte) 4));
                                ov9 ov9Var9 = this.b;
                                p77 p77Var = ov9Var9.k;
                                ix9 ix9Var = ov9Var9.F;
                                jx9 jx9Var = ov9Var9.H;
                                kx9 kx9Var = ov9Var9.I;
                                Size size = ov9Var9.q;
                                ov9 ov9Var10 = this.b;
                                ((ox9) p77Var.b).i.post(new dy6(p77Var, new lv9(ix9Var, jx9Var, kx9Var, size, ov9Var10.N, ov9Var10.I()), z2, (byte) 22));
                                ov9 ov9Var11 = this.b;
                                if (z) {
                                    ov9Var11.o();
                                    return;
                                }
                                ix9 ix9Var2 = ov9Var11.E;
                                ov9 ov9Var12 = this.b;
                                if (ix9Var2 != ov9Var12.F) {
                                    ov9Var12.d0(ov9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            ov9 ov9Var13 = this.b;
                            if (z4) {
                                ov9Var13.z("active request submission failed", e2, false);
                                return;
                            } else if (ov9Var13.I == kx9.FPS_60) {
                                ov9Var13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                ov9Var13.R(e2);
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
