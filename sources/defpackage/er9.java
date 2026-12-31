package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class er9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final jr9 b;

    public er9(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                if (jr9Var.A == cameraCaptureSession) {
                    jr9Var.A = null;
                    jr9Var.C = null;
                    jr9Var.q0 = false;
                    return;
                }
                return;
            default:
                if (jr9Var.z == cameraCaptureSession) {
                    jr9Var.z = null;
                    jr9Var.B = null;
                    jr9Var.Q = false;
                    jr9Var.j.b("capture session closed");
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
                    jr9 jr9Var = this.b;
                    if (device == jr9Var.s0) {
                        jr9Var.z("standby session configuration failed", null, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                jr9 jr9Var2 = this.b;
                if (jr9Var2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    jr9 jr9Var3 = this.b;
                    if (device2 != jr9Var3.y) {
                        jr9Var2 = jr9Var3;
                    } else {
                        if (jr9Var3.z == cameraCaptureSession) {
                            jr9Var3.z = null;
                            jr9Var3.B = null;
                        }
                        if (jr9Var3.V) {
                            jr9 jr9Var4 = this.b;
                            if (jr9Var4.y != null && !jr9Var4.Z) {
                                boolean z = this.b.n0;
                                jr9 jr9Var5 = this.b;
                                if (z) {
                                    jr9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (jr9Var5.I == gt9.FPS_60) {
                                    jr9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    jr9Var5.R(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                mr9 mr9Var = jr9Var2.j;
                mr9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        hr9 hr9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    jr9 jr9Var = this.b;
                    CameraDevice cameraDevice = jr9Var.s0;
                    if (device == cameraDevice && (surface = jr9Var.u) != null && (hr9Var = jr9Var.t0) != null) {
                        try {
                            jr9Var.A = cameraCaptureSession;
                            jr9Var.C = jr9Var.v(cameraDevice, surface, hr9Var, false, true);
                            CaptureRequest build = this.b.C.build();
                            jr9 jr9Var2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, jr9Var2.B1, jr9Var2.n);
                            jr9 jr9Var3 = this.b;
                            jr9Var3.q0 = true;
                            jr9Var3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + jr9.y(this.b.I0));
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
                    jr9 jr9Var4 = this.b;
                    CameraDevice cameraDevice2 = jr9Var4.y;
                    if (device2 == cameraDevice2) {
                        jr9Var4.z = cameraCaptureSession;
                        try {
                            jr9Var4.F = jr9Var4.G;
                            if (cameraDevice2 != null && jr9Var4.t != null) {
                                jr9Var4.B = jr9Var4.v(cameraDevice2, jr9Var4.t, jr9Var4.g(), true, true);
                                zr9 zr9Var = this.b.v;
                                if (zr9Var != null) {
                                    Handler handler = zr9Var.E;
                                    if (zr9Var.W0 && handler != null) {
                                        handler.post(new vr9(zr9Var, (byte) 5));
                                    }
                                }
                                if (this.b.n0 && this.b.u0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                jr9 jr9Var5 = this.b;
                                if (jr9Var5.X && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = jr9Var5.z;
                                CaptureRequest.Builder builder = jr9Var5.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), jr9Var5.B1, jr9Var5.n);
                                }
                                boolean z3 = this.b.e0;
                                jr9 jr9Var6 = this.b;
                                if (!z3) {
                                    jr9Var6.n.removeCallbacks(jr9Var6.p1);
                                    jr9 jr9Var7 = this.b;
                                    jr9Var7.n.postDelayed(jr9Var7.p1, 2000L);
                                } else {
                                    jr9Var6.Z();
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
                                mr9 mr9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(jr9.y(this.b.I0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(jr9.y(this.b.G0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + jr9.y(this.b.J0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                mr9Var.b(sb.toString());
                                jr9 jr9Var8 = this.b;
                                jr9Var8.c.post(new xq9(jr9Var8, (byte) 4));
                                jr9 jr9Var9 = this.b;
                                g88 g88Var = jr9Var9.k;
                                et9 et9Var = jr9Var9.F;
                                ft9 ft9Var = jr9Var9.H;
                                gt9 gt9Var = jr9Var9.I;
                                Size size = jr9Var9.q;
                                jr9 jr9Var10 = this.b;
                                ((kt9) g88Var.b).i.post(new pv6(g88Var, new gr9(et9Var, ft9Var, gt9Var, size, jr9Var10.N, jr9Var10.I()), z2, (byte) 22));
                                jr9 jr9Var11 = this.b;
                                if (z) {
                                    jr9Var11.o();
                                    return;
                                }
                                et9 et9Var2 = jr9Var11.E;
                                jr9 jr9Var12 = this.b;
                                if (et9Var2 != jr9Var12.F) {
                                    jr9Var12.d0(jr9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            jr9 jr9Var13 = this.b;
                            if (z4) {
                                jr9Var13.z("active request submission failed", e2, false);
                                return;
                            } else if (jr9Var13.I == gt9.FPS_60) {
                                jr9Var13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                jr9Var13.R(e2);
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
